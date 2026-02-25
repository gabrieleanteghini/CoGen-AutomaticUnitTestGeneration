package com.example.Additional;

import com.example.Configuration.Config;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.*;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JUnitForAllClasses {
    private static Config config;

    public static void main(String[] args) throws IOException {
        config = Config.loadConfig("config.json");

        System.out.println("Starting JUnit test generation...");

        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);

        // Chiede all'utente il percorso del file
        System.out.println("Please enter the path of the Java file:");
        String filePath = scanner.nextLine();

        // Legge il contenuto del file specificato
        String javaFileContent = new String(Files.readAllBytes(Paths.get(filePath))).trim();

        // Ottieni i nomi delle classi presenti nel file
        List<String> classNames = getClassNames(javaFileContent);

        // Genera i test per tutte le classi trovate
        generateTestsForAllClasses(javaFileContent, filePath, classNames);
    }

    private static List<String> getClassNames(String javaFileContent) {
        List<String> classNames = new ArrayList<>();
        String[] lines = javaFileContent.split("\n");
        Pattern classPattern = Pattern.compile("class\\s+(\\w+)\\s*\\{?");
        for (String line : lines) {
            line = line.trim();
            Matcher matcher = classPattern.matcher(line);
            if (matcher.find()) {
                String className = matcher.group(1); // Ottieni il nome della classe
                classNames.add(className);
            }
        }
        return classNames;
    }

    private static void generateTestsForAllClasses(String javaFileContent, String filePath, List<String> classNames) throws IOException {
        StringBuilder allTests = new StringBuilder();
        for (String className : classNames) {
            try {
                String junitTests = generateJUnitTests(javaFileContent, className);
                allTests.append(junitTests).append("\n\n");
                // Aggiunta per salvare i test nel file con nome ClassNameTest.java
                saveTestsToFile(javaFileContent, className, filePath, junitTests);
            } catch (Exception e) {
                System.out.println("Error while generating Test for class: " + className);
                e.printStackTrace();
            }
        }
    }

    private static void saveTestsToFile(String javaFileContent, String className, String filePath, String junitTests) throws IOException {
        // Estrai il contenuto del codice Java tra i blocchi ```java
        String extractedCode = extractCode(junitTests);

        // Ottieni il pacchetto della classe
        String packageName = getPackageName(javaFileContent);

        // Controlla se il codice generato contiene già la dichiarazione del pacchetto
        if (!extractedCode.startsWith("package ")) {
            // Aggiungi la dichiarazione del pacchetto all'inizio del codice estratto
            extractedCode = "package " + packageName + ";\n\n" + extractedCode;
        }

        // Aggiungi i nomi delle classi nei commenti
        extractedCode = "// Generated JUnit tests for class: " + className + "\n" + extractedCode;

        // Determina la directory dei test
        Path testDir = Paths.get(filePath).getParent().resolve("../../../../../test/java").resolve(packageName.replace('.', '/'));
        Files.createDirectories(testDir);

        // Nome del file basato sul nome della classe
        String outputFileName = className + "Test.java";
        String outputFilePath = testDir.resolve(outputFileName).toString();

        // Salva i test JUnit generati nel file
        Files.write(Paths.get(outputFilePath), extractedCode.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

        System.out.println("JUnit tests saved to: " + outputFilePath);
    }

    private static String generateJUnitTests(String classCode, String className) throws IOException {
        StringBuilder junitTests = new StringBuilder();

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
        userMessage.addProperty("content", "I have the following Java class:\n\n" + classCode + "\n\nPlease generate JUnit tests that cover all scenarios for the class " + className + " in the above file.");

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
                junitTests.append(content); // Aggiungi i test JUnit generati dall'AI
                return junitTests.toString();
            } catch (SocketTimeoutException e) {
                retryCount--;
                if (retryCount == 0) {
                    throw e;
                }
            }
        }
        return junitTests.toString();
    }

    private static String getPackageName(String javaFileContent) {
        String[] lines = javaFileContent.split("\n");
        for (String line : lines) {
            line = line.trim();
            if (line.startsWith("package ")) {
                return line.substring(8, line.length() - 1).trim();
            }
        }
        return "defaultPackage";
    }

    private static String extractCode(String response) {
        // Estrai il codice Java tra i blocchi ```java
        int startIndex = response.indexOf("```java");
        int endIndex = response.indexOf("```", startIndex + 7);
        if (startIndex != -1 && endIndex != -1) {
            return response.substring(startIndex + 7, endIndex).trim();
        }
        return response;
    }
}
