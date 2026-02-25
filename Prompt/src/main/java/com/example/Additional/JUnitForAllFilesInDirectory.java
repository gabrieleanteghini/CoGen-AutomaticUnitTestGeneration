package com.example.Additional;

import com.example.Configuration.Config;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.*;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JUnitForAllFilesInDirectory {
    private static Config config;

    public static void main(String[] args) throws IOException {
        config = Config.loadConfig("config.json");

        System.out.println("Starting JUnit test generation...");

        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);

        // Chiede all'utente il percorso della directory
        System.out.println("Please enter the path of the project directory:");
        String projectDirPath = scanner.nextLine();

        // Trova tutti i file Java nella directory specificata e nelle sue sottodirectory
        List<Path> javaFiles = findJavaFiles(Paths.get(projectDirPath, "src/main"));

        // Genera test per ogni file Java trovato
        for (Path javaFilePath : javaFiles) {
            System.out.println("Analyzing file: " + javaFilePath);

            // Legge il contenuto del file
            String javaClass = new String(Files.readAllBytes(javaFilePath)).trim();

            // Ottieni i nomi dei metodi presenti nella classe
            List<String> methodNames = getMethodNames(javaClass);

            System.out.print("Generating test for the class containing methods: [");
            for (int i = 0; i < methodNames.size() - 1; i++) {
                if (i < methodNames.size() - 2) {
                    System.out.print(methodNames.get(i) + ", ");
                } else {
                    System.out.println(methodNames.get(i) + "]");
                }
            }

            try {
                // Genera i test JUnit
                String junitTests = generateJUnitTests(javaClass);

                // Estrai il contenuto del codice Java tra i blocchi ```java
                String extractedCode = extractCode(junitTests);

                // Ottieni il nome della classe
                String className = getClassName(javaClass);

                // Ottieni il pacchetto della classe
                String packageName = getPackageName(javaClass);

                // Controlla se il codice generato contiene già la dichiarazione del pacchetto
                if (!extractedCode.startsWith("package ")) {
                    // Aggiungi la dichiarazione del pacchetto all'inizio del codice estratto
                    extractedCode = "package " + packageName + ";\n\n" + extractedCode;
                }

                // Aggiungi il nome della classe nei commenti
                extractedCode = "// Generated JUnit tests for class: " + className + "\n" + extractedCode;

                // Determina la directory dei test
                Path testDir = javaFilePath.getParent().resolve("../../../../../test/java").resolve(packageName.replace('.', '/'));
                Files.createDirectories(testDir);

                String outputFilePath = testDir.resolve(className + "Test.java").toString();

                // Salva i test JUnit generati nel file
                Files.write(Paths.get(outputFilePath), extractedCode.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

                System.out.println("JUnit tests saved to: " + outputFilePath);
            } catch (Exception e) {
                System.out.println("Error generating tests for file: " + javaFilePath);
                e.printStackTrace();
            }
        }

        System.out.println("JUnit test generation completed.");
    }

    private static List<Path> findJavaFiles(Path dir) throws IOException {
        List<Path> javaFiles = new ArrayList<>();
        Files.walk(dir)
                .filter(p -> p.toString().endsWith(".java"))
                .forEach(javaFiles::add);
        return javaFiles;
    }

    private static List<String> getMethodNames(String javaClass) {
        List<String> methodNames = new ArrayList<>();
        String[] lines = javaClass.split("\n");
        Pattern methodPattern = Pattern.compile("(public|protected|private|static|final|synchronized|native|abstract) +([a-zA-Z\\d<>]+\\s+)*(\\w+) *\\(.*?\\) *\\{?");
        for (String line : lines) {
            line = line.trim();
            Matcher matcher = methodPattern.matcher(line);
            if (matcher.find()) {
                String methodName = matcher.group(3); // Ottieni il nome del metodo
                methodNames.add(methodName);
            }
        }

        // Aggiungi il costruttore se esiste
        String className = getClassName(javaClass);
        if (!className.equals("UnknownClass")) {
            methodNames.add(className); // Aggiungi il costruttore come metodo
        }

        return methodNames;
    }

    private static String generateJUnitTests(String classCode) throws IOException {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();

        JsonObject systemMessage = new JsonObject();
        systemMessage.addProperty("role", "system");
        systemMessage.addProperty("content", "You are an AI assistant that helps people find information.");

        JsonObject userMessage = new JsonObject();
        userMessage.addProperty("role", "user");
        userMessage.addProperty("content", "I have the following Java class with multiple methods:\n\n" + classCode + "\n\nPlease generate JUnit tests that cover all scenarios for all methods, including the constructor in the above class.");

        JsonArray messages = new JsonArray();
        messages.add(systemMessage);
        messages.add(userMessage);

        JsonObject requestBody = new JsonObject();
        requestBody.add("messages", messages);

        Request request = new Request.Builder()
                .url(config.getEndpoint() + "/openai/deployments/" + config.getModel() + "/chat/completions?api-version=" + config.getApiVersion())
                .post(RequestBody.create(requestBody.toString(), MediaType.parse("application/json")))
                .addHeader("api-key", config.getApiKey())
                .build();

        int retryCount = 3;
        while (retryCount > 0) {
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    throw new IOException("Unexpected code " + response);
                }

                String responseBody = response.body().string();
                Gson gson = new Gson();
                JsonObject jsonResponse = gson.fromJson(responseBody, JsonObject.class);
                String content = jsonResponse.getAsJsonArray("choices")
                        .get(0).getAsJsonObject()
                        .getAsJsonObject("message")
                        .get("content").getAsString();
                return content;
            } catch (SocketTimeoutException e) {
                retryCount--;
                if (retryCount == 0) {
                    throw e;
                }
            }
        }
        return null;
    }

    private static String extractCode(String response) {
        int startIndex = response.indexOf("```java");
        int endIndex = response.indexOf("```", startIndex + 7);
        if (startIndex != -1 && endIndex != -1) {
            return response.substring(startIndex + 7, endIndex).trim();
        }
        return response;
    }

    private static String getClassName(String javaClass) {
        String[] lines = javaClass.split("\n");
        for (String line : lines) {
            line = line.trim();
            if (line.startsWith("public class ") || line.startsWith("class ")) {
                String[] tokens = line.split(" ");
                for (int i = 0; i < tokens.length; i++) {
                    if (tokens[i].equals("class")) {
                        return tokens[i + 1];
                    }
                }
            }
        }
        return "UnknownClass";
    }

    private static String getPackageName(String javaClass) {
        String[] lines = javaClass.split("\n");
        for (String line : lines) {
            line = line.trim();
            if (line.startsWith("package ")) {
                return line.substring(8, line.length() - 1).trim();
            }
        }
        return "defaultPackage";
    }
}
