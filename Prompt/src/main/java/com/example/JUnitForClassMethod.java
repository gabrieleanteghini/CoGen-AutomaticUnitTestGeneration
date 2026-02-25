package com.example;

import com.example.Configuration.Config;
import com.example.Configuration.PromptConfiguration;

import org.apache.commons.text.similarity.JaroWinklerSimilarity;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Duration;
import java.time.Instant;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.*;
import java.util.*;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class JUnitForClassMethod {
    private static Config config;
    private static final int MAX_LINES = 350;
    private static Logger logger = Logger.getLogger("MyLog");

    public static void main(String[] args) throws IOException, InterruptedException {
        PrintStream out = new PrintStream(new FileOutputStream("output.log", true));
        System.setOut(out);
        System.setErr(out);

        // Il tuo codice esistente
        System.out.println("Program started");

        if (args.length < 1 || args.length > 3) {
            System.out.println("Usage: java -jar JUnitForClassMethod.jar Project-Directory:<project_path> [Mode:0|1] [MaxAttempt:<value>]");
            return;
        }

        String projectPath = null;
        int maxAttempt = 4; // Default value
        boolean complexMode = false;

        for (String arg : args) {
            if (arg.startsWith("Project-Directory:")) {
                projectPath = arg.substring("Project-Directory:".length());
            } else if (arg.startsWith("Mode:")) {
                String modeString = arg.substring("Mode:".length()).trim();
                if ("1".equals(modeString)) {
                    complexMode = true;
                    System.out.println("Complex mode selected.");
                } else if ("0".equals(modeString)) {
                    complexMode = false;
                    System.out.println("Simple mode selected.");
                } else {
                    System.out.println("Invalid mode specified. Mode must be 0 (simple) or 1 (complex).");
                    return;
                }
            } else if (arg.startsWith("MaxAttempt:")) {
                try {
                    maxAttempt = Integer.parseInt(arg.substring("MaxAttempt:".length()).trim());
                    if (maxAttempt <= 0) {
                        System.out.println("MaxAttempt must be a positive integer.");
                        return;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid MaxAttempt value. It must be a positive integer.");
                    return;
                }
            }
        }

        if (projectPath == null) {
            System.out.println("Invalid arguments. Usage: java -jar JUnitForClassMethod.jar Project-Directory:<project_path> [Mode:0|1] [MaxAttempt:<value>]");
            return;
        }

        config = Config.loadConfig("config.json");

        System.out.println("Starting JUnit test generation...");

        // Create Excel workbook and sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Test Generation Times");
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Project Name");
        header.createCell(1).setCellValue("NameFile.java");
        header.createCell(2).setCellValue("Test File Name");  // Nuova colonna
        header.createCell(3).setCellValue("Method Name");
        header.createCell(4).setCellValue("Time for Test Generation(sec)");
        header.createCell(5).setCellValue("Number of Test Generated");
        header.createCell(6).setCellValue("Max Attempt");
        header.createCell(7).setCellValue("Attempt Stopped");
        header.createCell(8).setCellValue("Final Similarity");

        // Extract project name
        String projectName = extractProjectName(projectPath);

        String EXCEL_FILE_PATH = "test_generation_" + projectName + ".xlsx";

        // Traverse project directory to find .java files in src/main
        List<Path> javaFiles = new ArrayList<>();
        Files.walk(Paths.get(projectPath))
                .filter(path -> path.toString().endsWith(".java") && path.toString().contains("src/main"))
                .forEach(javaFiles::add);

        int rowCount = 1;

       // Process each .java file
    for (Path javaFilePath : javaFiles) {
        String javaClass = Files.readString(javaFilePath).trim();
        List<String> methodSignatures = extractMethodSignatures(javaClass);
        
        // Ottieni il nome del file senza estensione
        String baseFileName = javaFilePath.getFileName().toString();
        String fileNameWithoutExtension = baseFileName;
        if (fileNameWithoutExtension.lastIndexOf('.') > 0) {
            fileNameWithoutExtension = fileNameWithoutExtension.substring(0, fileNameWithoutExtension.lastIndexOf('.'));
        }

    for (String methodSignature : methodSignatures) {
        Instant start = Instant.now();  // Inizio misurazione tempo
        int[] processResult = processMethod(javaFilePath, javaClass, methodSignature, complexMode, maxAttempt);
        int testCount = processResult[0];
        int attemptStopped = processResult[1];
        double finalSimilarity = processResult[2] / 100.0; // convert to percentage

        Instant end = Instant.now();  // Fine misurazione tempo
        Duration duration = Duration.between(start, end);  // Calcolo della durata

        // Rimuove le parentesi graffe dalla methodSignature solo per la stampa
        String methodSignatureForPrint = methodSignature.replace("{", "").replace("}", "");

        // Deriva il nome del file di test
        String testFileName = fileNameWithoutExtension + "Test.java";

        System.out.printf("Time taken for generating tests for method '%s': %d seconds%n", methodSignatureForPrint, duration.getSeconds());

        // Write to Excel
        Row row = sheet.createRow(rowCount++);
        row.createCell(0).setCellValue(projectName);
        row.createCell(1).setCellValue(javaFilePath.getFileName().toString());
        row.createCell(2).setCellValue(testFileName);
        row.createCell(3).setCellValue(methodSignatureForPrint);
        row.createCell(4).setCellValue(duration.getSeconds());
        row.createCell(5).setCellValue(testCount);
        row.createCell(6).setCellValue(maxAttempt);
        row.createCell(7).setCellValue(attemptStopped);
        row.createCell(8).setCellValue(finalSimilarity * 100);
    }
}

         // Run updateTestClassNames after generating tests
        updateTestClassNames(projectPath);

        // Save the workbook to a file
        try (FileOutputStream fileOut = new FileOutputStream(EXCEL_FILE_PATH)) {
            workbook.write(fileOut);
        }

        workbook.close();
    }

    private static Set<String> readCommentedMethodsFromFile(String filePath) {
        Set<String> methods = new HashSet<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String methodName = line.trim();
                // Rimuovi il suffisso "Test" se presente
                if (methodName.endsWith("Test")) {
                    methodName = methodName.substring(0, methodName.length() - "Test".length()).trim();
                }
                methods.add(methodName);
            }
        } catch (IOException e) {
            System.err.println("Errore nella lettura del file: " + e.getMessage());
        }
        return methods;
    }

    private static void printMethods(Set<String> methods) {
        methods.forEach(System.out::println);
    }

    private static void updateExcelFile(String excelFilePath, Set<String> commentedMethods) {
        try (FileInputStream fis = new FileInputStream(excelFilePath);
             Workbook workbook = new XSSFWorkbook(fis);
             FileOutputStream fos = new FileOutputStream(excelFilePath)) {

            Sheet sheet = workbook.getSheetAt(0); // Assumi che i dati siano nella prima sheet
            
            // Aggiungi l'intestazione per la nuova colonna "Commented"
            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                headerRow = sheet.createRow(0);
            }
            int lastCellNum = headerRow.getLastCellNum();
            Cell commentedHeaderCell = headerRow.createCell(lastCellNum != -1 ? lastCellNum : 0);
            commentedHeaderCell.setCellValue("Commented");

            // Aggiungi l'intestazione per la nuova colonna "Number of Tests"
            Cell testCountHeaderCell = headerRow.createCell((lastCellNum != -1 ? lastCellNum : 0) + 1);
            testCountHeaderCell.setCellValue("Number of Tests");

            // Aggiungi una cella per ogni metodo indicando se è commentato e il numero di test
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell methodNameCell = row.getCell(2); // Assumi che i nomi dei metodi siano nella terza colonna
                if (methodNameCell == null) continue;

                String methodName = methodNameCell.getStringCellValue().trim();
                // Estrai solo il nome del metodo, rimuovi modificatori e tipo di ritorno
                String extractedMethodName = extractMethodName(methodName);

                // Stampa il metodo estratto e se è commentato
                System.out.println("Nome del metodo nella cella: " + methodName);
                System.out.println("Nome del metodo estratto: " + extractedMethodName);

                // Controlla se il metodo è commentato
                boolean isCommented = commentedMethods.contains(extractedMethodName);
                Cell commentedCell = row.createCell(lastCellNum); // La colonna aggiunta
                commentedCell.setCellValue(isCommented ? "Yes" : "No");

                // Ottieni il nome del file di test
                String fileName = row.getCell(1).getStringCellValue(); // Nome del file Java
                System.out.println("Nome del file di test: " + fileName);

                // Stampa il risultato finale per la riga
                System.out.println("Metodo commentato: " + (isCommented ? "Yes" : "No"));
            }

            workbook.write(fos);
            System.out.println("File Excel aggiornato con successo.");
        } catch (IOException e) {
            System.err.println("Errore nella scrittura del file Excel: " + e.getMessage());
        }
    }

    private static String extractMethodName(String methodString) {
        // Usa una regex per estrarre solo il nome del metodo
        Pattern pattern = Pattern.compile("\\b(\\w+)\\s*\\(.*?\\)\\s*(\\{|$)");
        Matcher matcher = pattern.matcher(methodString);
        if (matcher.find()) {
            return matcher.group(1).trim();
        }
        // Se non trova un match, restituisce il nome del metodo originale
        return methodString;
    }

    private static int countTestsInFile(String fileName) {
        int testCount = 0;
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName), StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line.trim().startsWith("@Test")) {
                    testCount++;
                }
            }
        } catch (IOException e) {
            System.err.println("Errore nella lettura del file di test: " + e.getMessage());
        }
        return testCount;
    }
    
    private static void extractClassAndMethodNames(String logFilePath, String classOutputFilePath, String methodOutputFilePath) {
        List<String> classNames = new ArrayList<>();
        List<String> methodNames = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(logFilePath))) {
            String line;
            boolean inFailuresSection = false;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("[ERROR] Failures:")) {
                    inFailuresSection = true;
                }

                if (inFailuresSection) {
                    if (line.startsWith("[ERROR]   ")) {
                        String testName = line.substring(10, line.indexOf(':')).trim();
                        String[] parts = testName.split("\\.");
                        if (parts.length == 2) {
                            classNames.add(parts[0]);
                            methodNames.add(parts[1]);
                        }
                    }

                    if (line.startsWith("[ERROR] Tests run:")) {
                        inFailuresSection = false;
                        break;
                    }
                }
            }

            // Scrivere i nomi delle classi e dei metodi nei file di output
            try (FileWriter classWriter = new FileWriter(classOutputFilePath);
                 FileWriter methodWriter = new FileWriter(methodOutputFilePath)) {
                for (String className : classNames) {
                    classWriter.write(className + System.lineSeparator());
                }
                for (String methodName : methodNames) {
                    methodWriter.write(methodName + System.lineSeparator());
                }
            }

            System.out.println("Saved class names to: " + classOutputFilePath);
            System.out.println("Saved method names to: " + methodOutputFilePath);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void extractResultsBlock(String logFilePath, String outputFilePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(logFilePath));
             FileWriter writer = new FileWriter(outputFilePath)) {
            String line;
            boolean inResultsSection = false;

            System.out.println("Starting to read the log file.");

            while ((line = br.readLine()) != null) {
                // Log per ogni riga letta
                System.out.println("Reading line: " + line);

                // Rileva l'inizio della sezione dei risultati
                if (line.contains("[INFO] Results:")) {
                    inResultsSection = true;
                    System.out.println("Entered results section");
                }

                if (inResultsSection) {
                    // Scrivi solo le righe non vuote
                    if (!line.trim().isEmpty()) {
                        System.out.println("Writing line to file: " + line);
                        writer.write(line + System.lineSeparator());
                    }
                }

                // Esce dalla sezione dei risultati
                if (line.contains("[INFO] BUILD FAILURE")) {
                    System.out.println("Exiting results section");
                    break;
                }
            }

            // Assicura che tutti i dati siano scritti su disco
            writer.flush();
            System.out.println("Saved results block to: " + outputFilePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<String> readLinesFromFile(String filePath) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line.trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lines;
    }

    private static void setupLogger() throws IOException {
        // Imposta il file di log
        FileHandler fileHandler = new FileHandler("output.log", true); // true per aggiungere al file, false per sovrascrivere
        logger.addHandler(fileHandler);

        // Imposta un formatter semplice (testo)
        SimpleFormatter formatter = new SimpleFormatter();
        fileHandler.setFormatter(formatter);

        // Disabilita la visualizzazione della console (opzionale)
        logger.setUseParentHandlers(false);
    }

    private static void commentMethodsInFile(File file, List<String> methodNames) {
        try {
            List<String> lines = Files.readAllLines(file.toPath());
            List<String> updatedLines = new ArrayList<>();
            boolean isInMethod = false;
            boolean shouldCommentTestAnnotation = false;
    
            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i).trim();
    
                // Verifica se la riga corrente contiene l'annotazione @Test
                if (line.startsWith("@Test")) {
                    // Verifica se la riga successiva contiene il metodo da commentare
                    String nextLine = lines.get(i + 1).trim();
                    for (String methodName : methodNames) {
                        if (nextLine.contains(methodName) && nextLine.endsWith("{")) {
                            shouldCommentTestAnnotation = true;
                            break;
                        }
                    }
    
                    // Se il metodo successivo deve essere commentato, commenta anche @Test
                    if (shouldCommentTestAnnotation) {
                        updatedLines.add("// " + lines.get(i));
                    } else {
                        updatedLines.add(lines.get(i));
                    }
                    continue;
                }
    
                // Se troviamo la dichiarazione di un metodo che deve essere commentato
                for (String methodName : methodNames) {
                    if (line.contains(methodName) && line.endsWith("{")) {
                        isInMethod = true;
                        break;
                    }
                }
    
                // Commenta la riga se siamo all'interno del metodo da commentare
                if (isInMethod) {
                    updatedLines.add("// " + lines.get(i));
                    if (line.equals("}")) { // Fine del metodo
                        isInMethod = false;
                        shouldCommentTestAnnotation = false; // Resetta lo stato per la prossima annotazione @Test
                    }
                } else {
                    updatedLines.add(lines.get(i)); // Copia la riga così com'è
                }
            }
    
            // Scrivi le linee aggiornate nuovamente nel file
            Files.write(file.toPath(), updatedLines);
            System.out.println("Processed file: " + file.getPath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }   

    public static void removeDuplicatesFromFile(String filepath) {
        try {
            // Leggi tutte le righe del file
            List<String> classNames = Files.readAllLines(Paths.get(filepath));

            // Usa un Set per rimuovere i duplicati
            Set<String> uniqueClassNames = new LinkedHashSet<>(classNames);

            // Scrivi nuovamente il file con i nomi delle classi unici
            Files.write(Paths.get(filepath), uniqueClassNames);

            System.out.println("Duplicati rimossi da " + filepath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void extractRunningTests(String logFilePath, String outputFilePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(logFilePath));
             FileWriter writer = new FileWriter(outputFilePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("[INFO] Running")) {
                    writer.write(line + System.lineSeparator());
                }
            }
            System.out.println("Saved running test details to: " + outputFilePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Set<String> runMavenTest(String projectPath, String logFilePath) {
        Set<String> errorFilePaths = new HashSet<>();
        try {
            ProcessBuilder pb = new ProcessBuilder("mvn", "test");
            pb.directory(new File(projectPath));
            pb.redirectOutput(new File(logFilePath));
            pb.redirectError(new File(logFilePath));
            Process process = pb.start();
            process.waitFor();

            // Print Maven output to terminal
            try (BufferedReader br = new BufferedReader(new FileReader(logFilePath))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line); // Print each line of the log file
                    // Check if there are errors and populate errorFilePaths accordingly
                    if (line.contains("COMPILATION ERROR") || line.contains("FAILURE") || line.contains("ERROR")) {
                        // Extract file path from log line if it indicates a failure or error
                        String errorFilePath = extractFilePathFromLog(line);
                        if (errorFilePath != null && errorFilePath.endsWith("Test.java")) {
                            errorFilePaths.add(errorFilePath);
                        }
                    }
                }
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        // Transform .java files to .txt and delete the .java files
        for (String filePath : errorFilePaths) {
            String txtFilePath = filePath.replace(".java", ".txt");
            transformJavaToTxt(filePath, txtFilePath);
            deleteFile(filePath);
            System.out.println("Transformed and deleted: " + filePath + " -> " + txtFilePath);
        }

        return errorFilePaths;
    }

    private static String extractFilePathFromLog(String logLine) {
        // Regular expression to extract Java file paths from log lines
        Pattern pattern = Pattern.compile("([\\w/]+\\.java)");
        Matcher matcher = pattern.matcher(logLine);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private static void transformJavaToTxt(String javaFilePath, String txtFilePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(javaFilePath));
             FileWriter writer = new FileWriter(txtFilePath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line + System.lineSeparator());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.delete()) {
            System.out.println("Deleted: " + filePath);
        } else {
            System.out.println("Failed to delete: " + filePath);
        }
    }

    private static int[] processMethod(Path javaFilePath, String javaClass, String methodSignature, boolean complexMode, int maxAttempt) throws IOException {
        int[] result = new int[3]; // To store testCount, attemptStopped, and finalSimilarity

        // Check the number of lines
        String[] lines = javaClass.split("\n");
        if (lines.length > MAX_LINES) {
            // Extract the method of interest and create a shortened version of the class
            javaClass = createShortenedClass(javaClass, methodSignature);
        }

        // Get the class name and package name
        String className = getClassName(javaClass);
        String packageName = getPackageName(javaClass);

        // Create an instance of PromptConfiguration
        PromptConfiguration promptConfig = new PromptConfiguration(config);

        boolean success = false;

        String junitTests = null, extractedCode = null;
        while(!success)
        {
            // Generate the prompt using PromptConfiguration
            junitTests = promptConfig.generatePrompt(className, javaClass, methodSignature);

            // Extract the Java code content between ```java blocks
            extractedCode = extractCode(junitTests);
            //System.out.println(extractedCode);

            // Check for the presence of code blocks and validate the extracted code
            if ((junitTests.contains("```java") && junitTests.contains("```")) || (junitTests.contains("'''java") && junitTests.contains("'''"))) {
                if (!extractedCode.trim().isEmpty()) {
                    success = true;
                }
            }
        }
        success = false;

        // Count the number of test methods generated
        int testCount = 0;

        // Check if the extracted code already contains the package declaration
        if (!extractedCode.startsWith("package ")) {
            // Add the package declaration at the beginning of the extracted code
            extractedCode = "package " + packageName + ";\n\n" + extractedCode;
        }

        // Replace the class name in the generated tests with the method name
        String methodName = getMethodName(methodSignature);
        extractedCode = extractedCode.replace("public class " + className + "Test {", "public class " + methodName + "Test {");

        // Determine the base src directory by going up to the 'src' directory
        Path srcDir = javaFilePath.getParent();
        while (srcDir != null && !srcDir.getFileName().toString().equals("src")) {
            srcDir = srcDir.getParent();
        }

        if (srcDir == null) {
            System.out.println("Could not determine 'src' directory from file path.");
            return result;
        }

        // Determine the test directory relative to src
        Path testDir = srcDir.resolve("test/java").resolve(packageName.replace('.', '/'));
        Files.createDirectories(testDir);

        String outputFilePath = testDir.resolve(methodName + "Test.java").toString();

        // Save the generated JUnit tests to the file
        Files.writeString(Paths.get(outputFilePath), extractedCode, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

        System.out.println("Test: \n" + extractedCode +"\n");

        if (complexMode) {
            // Compare the generated code with the original code and generate additional tests if necessary
            int attempt = 1;
            String generatedCode = "", extractedGeneratedCode = "";
            double similarityPercentage = 0.0;
            String generatedMethodCode = null;

            while (attempt <= maxAttempt) {
                System.out.println("\nAttempt " + attempt + " of " + maxAttempt);

                // Generate the code from the test
                while(!success)
                {
                    if (attempt == 1) {
                        generatedCode = promptConfig.generateCodeFromTests(methodSignature, extractedCode);
                        generatedMethodCode = extractCode(generatedCode);
                    } else {
                        generatedCode = promptConfig.generateCodeFromTestsAndCodePreviouslyGenerated(methodSignature, extractedCode, extractedGeneratedCode, similarityPercentage);
                        generatedMethodCode = extractCode(generatedCode);
                    }
                    if ((generatedCode.contains("```java") && generatedCode.contains("```")) || (generatedCode.contains("'''java") && generatedCode.contains("'''"))) {
                        if (!generatedMethodCode.trim().isEmpty()) {
                            success = true;
                        }
                    }
                }
                success = false;
                //System.out.println(generatedCode);
                // Print the original method code and the generated code
                System.out.println("\nOriginal Code:");
                String originalMethodCode = extractMethodCode(javaClass, methodSignature);
                System.out.println(originalMethodCode);
                System.out.println("\nGenerated Code:");
                String generatedMethodCodeExtracted = extractMethodCode(generatedMethodCode, methodSignature);
                //System.out.println(generatedMethodCode);
                if (generatedMethodCodeExtracted == null || generatedMethodCodeExtracted.trim().isEmpty()) {
                    System.out.println(generatedMethodCode);
                    generatedMethodCodeExtracted = generatedMethodCode;
                } else {
                    System.out.println(generatedMethodCodeExtracted);
                }

                // Compare the generated code with the original code
                similarityPercentage = compareCode(originalMethodCode, generatedMethodCodeExtracted);
                System.out.printf("\nSimilarity: %.2f%%\n", similarityPercentage);

                if (similarityPercentage >= 95) {
                    System.out.println("Generated code matches original code. Tests are complete.");

                    extractedCode = extractedCode.replace("public class " + className + "Test {", "public class " + methodName + "Test {");

                    testCount = countTestMethods(extractedCode);

                    // Add the final tests to the file
                    Files.writeString(Paths.get(outputFilePath), extractedCode, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

                    result[0] = testCount;
                    result[1] = attempt;
                    result[2] = (int) similarityPercentage;
                    return result;
                } else {
                    if (attempt != maxAttempt) {
                        System.out.println("\nGenerated code does not match original code. Generating additional tests...");
                    } else {
                        System.out.println("\nGenerated code does not match original code. Saving the last generated test.");
                    }

                    String additionalTests = null, extractedAdditionalTests = null;
                    
                    while(!success)
                    {
                        // Generate additional tests
                        additionalTests = promptConfig.generateAdditionalTests(methodSignature, extractedCode, extractedGeneratedCode, javaClass);
                        //System.out.println(additionalTests);

                        // Extract the additional tests
                        extractedAdditionalTests = extractCode(additionalTests);

                        //System.out.println(generatedCode);
                        if ((additionalTests.contains("```java") && additionalTests.contains("```")) || (additionalTests.contains("'''java") && additionalTests.contains("'''"))) {
                            if (!extractedAdditionalTests.trim().isEmpty()) {
                                success = true;
                            }
                        }
                    }
                    success = false;

                    // Merge the additional tests with the existing ones using the merge function
                    String mergedTests = null, mergedTestsExtacted = null;
                    while(!success)
                    {
                        mergedTests = promptConfig.mergeTests(extractedCode, extractedAdditionalTests);
                        //System.out.println(mergedTests);

                        // Remove comments
                        //System.out.println("\n");
                        mergedTestsExtacted = extractCode(mergedTests);
                        //System.out.println(mergedTestsExtacted);

                        //System.out.println(generatedCode);
                        if ((mergedTests.contains("```java") && mergedTests.contains("```")) || (mergedTests.contains("'''java") && mergedTests.contains("'''"))) {
                            if (!mergedTestsExtacted.trim().isEmpty()) {
                                success = true;
                            }
                        }
                    }
                    success = false;

                    // Check if the generated code already contains the package declaration
                    if (!mergedTestsExtacted.startsWith("package ")) {
                        // Add the package declaration at the beginning of the extracted code and the method name in the comments
                        mergedTestsExtacted = "package " + packageName + ";\n\n" + mergedTestsExtacted;
                    }

                    System.out.println("Test: \n" + mergedTestsExtacted +"\n");

                    if (attempt == maxAttempt) {
                        mergedTestsExtacted = mergedTestsExtacted.replace("public class " + className + "Test {", "public class " + methodName + "Test {");
                        testCount = countTestMethods(mergedTests);
                        result[0] = testCount;
                        result[1] = attempt;
                        result[2] = (int) similarityPercentage;
                    }

                    // Update the JUnit tests in the file
                    Files.writeString(Paths.get(outputFilePath), mergedTestsExtacted, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }

                attempt++;
            }
        } else {
            // Simple mode: Generate the tests once and save
            // Add the final tests to the file
            Files.writeString(Paths.get(outputFilePath), extractedCode, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            result[0] = countTestMethods(extractedCode);
            result[1] = 1; // Only one attempt in simple mode
            result[2] = 100; // Similarity is considered 100% in simple mode
        }

        // JUnit tests saved to the following directory
        System.out.println("\nJUnit tests saved to: " + outputFilePath);

        return result;
    }

    private static List<String> extractMethodSignatures(String javaClass) {
        List<String> methodSignatures = new ArrayList<>();
        Pattern pattern = Pattern.compile("((public|protected|private|static|\\s) +\\w+ +\\w+ *\\(.*?\\)) *(\\{?|[^;])");
        java.util.regex.Matcher matcher = pattern.matcher(javaClass);
    
        while (matcher.find()) {
            methodSignatures.add(matcher.group(1).trim());
        }
        return methodSignatures;
    }
    

    private static String createShortenedClass(String javaClass, String methodSignature) {
        String className = getClassName(javaClass);
        String packageName = getPackageName(javaClass);
        String methodCode = extractMethodCode(javaClass, methodSignature);

        return "package " + packageName + ";\n\n" +
                "public class " + className + " {\n" +
                methodCode +
                "\n}";
    }

    private static String getClassName(String javaClass) {
        for (String line : javaClass.split("\n")) {
            if (line.trim().startsWith("public class ")) {
                String[] parts = line.split(" ");
                for (int i = 0; i < parts.length; i++) {
                    if ("class".equals(parts[i])) {
                        return parts[i + 1];
                    }
                }
            }
        }
        return "";
    }

    private static String getPackageName(String javaClass) {
        for (String line : javaClass.split("\n")) {
            if (line.trim().startsWith("package ")) {
                return line.replace("package", "").replace(";", "").trim();
            }
        }
        return "";
    }

    private static String extractMethodCode(String javaClass, String methodSignature) {
        String[] lines = javaClass.split("\n");
        StringBuilder methodCode = new StringBuilder();
        boolean insideMethod = false;
        int braceCount = 0;

        for (String line : lines) {
            line = line.trim();
            if (line.contains(methodSignature) && line.contains("(") && line.contains(")")) {
                insideMethod = true;
            }
            if (insideMethod) {
                methodCode.append(line).append("\n");
                if (line.contains("{")) {
                    braceCount++;
                }
                if (line.contains("}")) {
                    braceCount--;
                }
                if (braceCount == 0) {
                    break;
                }
            }
        }

        return methodCode.toString().trim();
    }

    private static String extractCode(String response) {
        // Use regex to find only blocks of code specifically delimited by ```java ... ``` or '''java ... '''
        Pattern pattern = Pattern.compile(
            "```java\\s+(.*?)```|'''java\\s+(.*?)'''", 
            Pattern.DOTALL
        );
        java.util.regex.Matcher matcher = pattern.matcher(response);
        StringBuilder extractedCode = new StringBuilder();
    
        // Concatenate all code blocks that match the specified delimiters
        while (matcher.find()) {
            if (matcher.group(1) != null) {
                extractedCode.append(matcher.group(1).trim()).append("\n");
            } else if (matcher.group(2) != null) {
                extractedCode.append(matcher.group(2).trim()).append("\n");
            }
        }
    
        return extractedCode.toString().trim();
    }    
    

    private static String getMethodName(String methodSignature) {
        methodSignature = methodSignature.trim();
        int endIndex = methodSignature.indexOf('(');
        if (endIndex != -1) {
            methodSignature = methodSignature.substring(0, endIndex).trim();
        }
        String[] parts = methodSignature.split(" ");
        return parts[parts.length - 1];
    }

    private static double compareCode(String originalCode, String generatedCode) {
        String normalizedOriginal = normalizeCode(originalCode);
        String normalizedGenerated = normalizeCode(generatedCode);

        JaroWinklerSimilarity jaroWinklerSimilarity = new JaroWinklerSimilarity();
        double similarityScore = jaroWinklerSimilarity.apply(normalizedOriginal, normalizedGenerated);

        return similarityScore * 100;
    }

    private static String normalizeCode(String code) {
        // Remove comments
        String codeWithoutComments = code.replaceAll("/\\*.*?\\*/|//.*(?=\\n)", "").replaceAll("\\n", " ");
        // Remove unnecessary whitespace and normalize spaces
        String normalizedCode = codeWithoutComments.replaceAll("\\s+", " ").trim();
        // Replace 'this.' with ''
        normalizedCode = normalizedCode.replaceAll("this\\.", "");
        return normalizedCode;
    }
    

    private static int countTestMethods(String code) {
        String[] lines = code.split("\n");
        int count = 0;
        for (String line : lines) {
            if (line.trim().startsWith("@Test")) {
                count++;
            }
        }
        return count;
    }

    private static String extractProjectName(String projectPath) {
        Path path = Paths.get(projectPath);
        return path.getFileName().toString();
    }
    
    private static void updateTestClassNames(String projectPath) {
        try {
            System.out.println(projectPath);
            List<Path> testFiles = new ArrayList<>(); 
            Path testDir = Paths.get(projectPath, "src/test/java");

            // Collect all .java files in the test directory
            Files.walk(testDir)
                    .filter(path -> path.toString().endsWith(".java"))
                    .forEach(testFiles::add);
    
            for (Path testFilePath : testFiles) {
                // Estrai il nome della classe di test dal nome del file
                String expectedClassName = testFilePath.getFileName().toString().replace(".java", "");
    
                // Leggi il contenuto del file di test
                String testClassContent = Files.readString(testFilePath, StandardCharsets.UTF_8);
                
                // Rileggi il file riga per riga e crea il contenuto aggiornato
                StringBuilder updatedContent = new StringBuilder();
                boolean classDeclarationReplaced = false;
    
                String[] lines = testClassContent.split("\n");
                for (String line : lines) {
                    String trimmedLine = line.trim();
    
                    if (trimmedLine.startsWith("public class ") || trimmedLine.startsWith("class ")) {
                        // Sostituisci completamente la riga della dichiarazione della classe
                        updatedContent.append("public class ").append(expectedClassName).append(" {\n");
                        classDeclarationReplaced = true;
    
                        // Skip the next line if it contains the opening brace
                        if (line.endsWith("{")) {
                            continue;
                        }
                    } else {
                        // Aggiungi le righe successive non modificate
                        updatedContent.append(line).append("\n");
                    }
                }
    
                // Se la dichiarazione della classe era stata trovata e modificata
                if (classDeclarationReplaced) {
                    // Riscrivi il file con le modifiche
                    Files.writeString(testFilePath, updatedContent.toString(), StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING);
                    System.out.println("Updated class declaration in file: " + testFilePath);
                }
            }
        } catch (IOException e) {
            System.err.println("Error updating test class names: " + e.getMessage());
        }
    }

}