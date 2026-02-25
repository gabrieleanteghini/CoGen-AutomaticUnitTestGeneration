# Automated Testing Tool

The Automated Testing Tool is designed to automatically generate JUnit tests for specific methods in Java classes. This README provides detailed instructions on how to install, configure, and use the tool effectively.

## Installation

1. **Java Installation:**
   - Ensure that Java is installed on your machine. You can download it from [java.com](https://www.java.com/).

2. **Download the JAR File:**
   - Download the executable JAR file `AutomatedTesting-0.0.1-SNAPSHOT-jar-with-dependencies.jar` from the repository.

## Configuration

1. **Config File:**
   - Copy `config.example.json` to `config.json`
   - Modify the `config.json` file with your Azure OpenAI credentials (endpoint, API key, API version, and model name)
   - **⚠️ Important:** Never commit `config.json` to version control. It is already in `.gitignore`

## Usage

To run the Automated Testing Tool, follow these steps:

### Command Format

Navigate to the directory containing the JAR file and execute the following command:

```bash
java -jar AutomatedTesting-0.0.1-SNAPSHOT-jar-with-dependencies.jar File-Directory:<absolute_file_path> Method-Name:<method_signature> [Mode:0|1] [Max-Attempt:<max_attempt_value>]
```

Replace placeholders with the following values:

- `<absolute_file_path>`: Absolute path to the Java file you want to analyze.
- `<method_signature>`: Full signature of the method for which you want to generate JUnit tests.
- `[Mode:0|1]`: (Optional) Mode of operation. Use `0` for Simple mode and `1` for Complex mode.
- `[Max-Attempt:<max_attempt_value>]`: (Optional) Maximum number of attempts for test generation (integer value, default is 4 if not specified) for the Mode 1.

### Examples

#### Complex Mode (Mode 1) Example

In Complex mode, the tool iteratively refines the generated test code to match the original method's behavior closely. Here's an example:

```bash
java -jar AutomatedTesting-0.0.1-SNAPSHOT-jar-with-dependencies.jar File-Directory:'/Users/gabrieleanteghini/Desktop/demo/src/main/java/com/example/Utente.java' Method-Name:'public Utente(String nome, String cognome, String email, String password, int eta)' Mode:1 Max-Attempt:3
```

**Output:**
```
Complex mode selected.
Starting JUnit test generation...
Attempt 1 of 3

Original Code:
public Utente(String nome, String cognome, String email, String password, int eta) {
this.nome = nome;
this.cognome = cognome;
this.email = email;
this.password = password;
this.eta = eta;
}

Generated Code:
public Utente(String nome, String cognome, String email, String password, int eta) {
this.nome = nome;
this.cognome = cognome;
this.email = email;
this.password = password;
this.eta = (eta < 0) ? 0 : eta;
}
Similarity: 98.11%
Generated code matches original code. Tests are complete.

JUnit tests saved to: /Users/gabrieleanteghini/Desktop/demo/src/test/java/com/example/UtenteTest.java
```

#### Simple Mode (Mode 0) Example

In Simple mode, the tool generates basic JUnit tests without iterative refinement. Here's an example:

```bash
java -jar AutomatedTesting-0.0.1-SNAPSHOT-jar-with-dependencies.jar File-Directory:'/Users/gabrieleanteghini/Desktop/demo/src/main/java/com/example/Utente.java' Method-Name:'public Utente(String nome, String cognome, String email, String password, int eta)' Mode:0
```

**Output:**
```
Simple mode selected.
Starting JUnit test generation...

JUnit tests saved to: /Users/gabrieleanteghini/Desktop/demo/src/test/java/com/example/UtenteTest.java
```

### Error Handling

If an incorrect mode or an unsupported parameter is provided, the tool will display an error message. Here are examples of such scenarios:

**Invalid Mode Example:**
```bash
java -jar AutomatedTesting-0.0.1-SNAPSHOT-jar-with-dependencies.jar File-Directory:'/Users/gabrieleanteghini/Desktop/demo/src/main/java/com/example/Utente.java' Method-Name:'public Utente(String nome, String cognome, String email, String password, int eta)' Mode:6 Max-Attempt:3
```
**Output:**
```
Invalid mode specified. Mode must be 0 (simple) or 1 (complex).
```

**Invalid Parameter Example in Simple Mode:**
```bash
java -jar AutomatedTesting-0.0.1-SNAPSHOT-jar-with-dependencies.jar File-Directory:'/Users/gabrieleanteghini/Desktop/demo/src/main/java/com/example/Utente.java' Method-Name:'public Utente(String nome, String cognome, String email, String password, int eta)' Mode:0 Max-Attempt:3
```
**Output:**
```
Parameter Max-Attempt is not applicable in Simple mode (Mode 0).
```

Ensure accurate Java file paths and method signatures to avoid execution errors. Refer to the documentation for further assistance or troubleshooting.

### Notes

- If `Max-Attempt` is not specified, the default value is 4 for the Mode 1.
- Ensure that the Java file path and method name are correct to avoid errors during execution.
- For further assistance or issues, refer to the documentation.