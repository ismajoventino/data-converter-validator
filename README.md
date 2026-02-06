# Data Converter & Validator

A Java utility class for converting and validating common data types including strings, numbers, CPF, and email addresses.

## Features

- Convert String to Integer with error handling
- Convert String to Double with error handling
- Validate CPF format (XXX.XXX.XXX-XX)
- Validate email format
- Auto-detect data type (Integer, Double, CPF, Email, or Text)

## Technologies

- Java 8+
- String manipulation (charAt, indexOf, length)
- Exception handling
- Wrapper classes (Integer, Double)

## How to Run
```bash
javac -d bin src/com/ismael/datavalidator/*.java
java -cp bin com.ismael.datavalidator.Main
```

## What I Learned

- Working with wrapper classes
- String validation without regex
- Try-catch for error handling
- Static utility methods
- Multiple exception types

## Author

Ismael - [GitHub](https://github.com/ismajoventino)
