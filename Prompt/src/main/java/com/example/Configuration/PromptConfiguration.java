package com.example.Configuration;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.*;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;

public class PromptConfiguration {
    private Config config;

    public PromptConfiguration(Config config) {
        this.config = config;
    }

    public String generatePrompt(String className, String classCode, String methodName) throws IOException {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();

        JsonObject systemMessage = new JsonObject();
        systemMessage.addProperty("role", "system");
        systemMessage.addProperty("content", "You are an AI assistant that helps people find information.");

        JsonObject userMessage = new JsonObject();
        if (methodName.equals(className)) {
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", "I have the following Java class with multiple methods:\n" + classCode +
                "\n\nPlease generate JUnit tests that cover all scenarios for the constructor of the above class." +
                "Use this import if necessary:\nimport static org.junit.jupiter.api.Assertions.*;\nimport org.junit.jupiter.api.*;.\""+
                "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
                "\nDon't add comment on the code.");
        } else {
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", "I have the following Java class with multiple methods:\n" + classCode + 
                "\n\nPlease generate JUnit tests for the method " + methodName + " in the above class." +
                "Use this import if necessary:\n import static org.junit.jupiter.api.Assertions.*; \nimport org.junit.jupiter.api.*;"+
                "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
                "\nDon't add comment on the code.");
        }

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

        return executeRequest(client, request);
    }

    public String generateCodeFromTests(String methodName, String junitTests) throws IOException {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();

        JsonObject systemMessage = new JsonObject();
        systemMessage.addProperty("role", "system");
        systemMessage.addProperty("content", "You are an AI assistant that helps people find information.");

        JsonObject userMessage = new JsonObject();
        if (methodName.equals(getClassNameFromTests(junitTests))) {
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", "I have the following JUnit tests:\n" + junitTests + "\n"+
                "Please generate only the Java constructor based on these tests, write only the code for the constructor specified, exclude the others methods." +
                "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
                "\nDon't add comment on the code.");
        } else {
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", "I have the following JUnit tests:\n" + junitTests + "\n" +
                "Please generate only the Java method for " + methodName + " based on these tests, write only the code for the method specified." +
                "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
                "\nDon't add comment on the code.");
        }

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

        return executeRequest(client, request);
    }

    public String generateCodeFromTestsAndCodePreviouslyGenerated(String methodName, String junitTests, String previousGeneratedCode, double similarity) throws IOException {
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
        userMessage.addProperty("content", "I have the following JUnit tests:\n" + junitTests + 
            "\nPlease generate only the Java method for " + methodName + " based on these tests." +
            "\n Here is the previous generated code:\n" + previousGeneratedCode + "\nthat did not match the original code, with a Jaro Winkler Similarity of " + similarity + "." + 
            "\nChange the previous generated code with the right adjustment." +
            "\nWrap the generated code in the following format:\n'''java\n// your code\n'''" +
            "\nDon't add comment on the code.");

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

        return executeRequest(client, request);
    }

    public String generateAdditionalTests(String methodName, String existingTests, String generatedCode, String originalCode) throws IOException {
        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();

        JsonObject systemMessage = new JsonObject();
        systemMessage.addProperty("role", "system");
        systemMessage.addProperty("content", "You are an AI assistant that helps people find information.");

        JsonObject userMessage = new JsonObject();
        if (methodName.equals(getClassNameFromCode(originalCode))) {
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", "I have the following JUnit tests:\n" + existingTests + 
                "\nI have the following generated code:\n" + generatedCode + "\nI have the original code:\n" + originalCode + 
                "\nPlease generate additional JUnit tests that cover scenarios missing in the existing tests for the constructor in the above original code and merge the tests together." +
                "Use this import if necessary:\nimport static org.junit.jupiter.api.Assertions.*; \n import org.junit.jupiter.api.*;." +
                "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
                "\nDon't add comment on the code.");
        } else {
            userMessage.addProperty("role", "user");
            userMessage.addProperty("content", "I have the following JUnit tests:\n" + existingTests + 
                "\nI have the following generated code:\n" + generatedCode + "\nI have the original code:\n" + originalCode + 
                "\nPlease generate additional JUnit tests that cover scenarios missing in the existing tests for the method " + methodName + " in the above original code and merge the tests together." +
                "Use this import if necessary:\n import static org.junit.jupiter.api.Assertions.*; \nimport org.junit.jupiter.api.*;." +
                "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
                "\nDon't add comment on the code.");
        }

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

        return executeRequest(client, request);
    }

    public String mergeTests(String existingTests, String newTests) throws IOException {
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
        userMessage.addProperty("content", "Here are the existing JUnit tests:\n" + existingTests + 
            "\nHere are the new JUnit tests:\n" + newTests + "\nPlease merge them and return the combined tests compilable." +
            "Wrap the generated code in the following format:\n'''java\n// your code\n'''" +
            "Give me only the Merge Code and don't add comment on the code.");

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

        return executeRequest(client, request);
    }

    private String executeRequest(OkHttpClient client, Request request) throws IOException {
        int retryCount = 3;
        while (retryCount > 0) {
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    throw new IOException("Unexpected code " + response);
                }

                String responseBody = response.body().string();
                Gson gson = new Gson();
                JsonObject jsonResponse = gson.fromJson(responseBody, JsonObject.class);
                return jsonResponse.getAsJsonArray("choices")
                        .get(0).getAsJsonObject()
                        .getAsJsonObject("message")
                        .get("content").getAsString();
            } catch (SocketTimeoutException e) {
                retryCount--;
                if (retryCount == 0) {
                    throw e;
                }
            }
        }
        return null;
    }

    private String getClassNameFromTests(String junitTests) {
        String[] lines = junitTests.split("\n");
        for (String line : lines) {
            if (line.contains("public class")) {
                return line.split(" ")[2];
            }
        }
        return null;
    }

    private String getClassNameFromCode(String code) {
        String[] lines = code.split("\n");
        for (String line : lines) {
            if (line.contains("public class")) {
                return line.split(" ")[2];
            }
        }
        return null;
    }
}
