# Program 04 – User-Defined Exception for Invalid Age

## Description
This Java program demonstrates user-defined exception handling by creating a custom exception named InvalidAgeException. It validates a person's age and throws an exception when the age is negative or below the minimum required age of 18.

## Concepts Used
- Exception Handling
- User-Defined Exceptions
- Custom Exception Class
- Checked Exceptions
- try-catch-finally
- throw Keyword
- throws Keyword
- Inheritance
- Scanner Class
- Conditional Statements

## Functionality
- Accepts age as input from the user.
- Validates whether the entered age is valid.
- Throws InvalidAgeException for negative age values.
- Throws InvalidAgeException when age is below 18.
- Displays eligibility status for valid age values.
- Handles custom exceptions using try-catch.
- Uses finally to execute cleanup operations.

## Exception Handling
- `throw`: Explicitly throws the custom exception.
- `throws`: Declares an exception that a method may generate.
- `try`: Contains code that may generate an exception.
- `catch`: Handles the generated exception.
- `finally`: Executes cleanup code after exception handling.

## Program Structure
```text
04-User-Defined-Exception-Invalid-Age/
│
├── program024.java
└── README.md
```

## How to Run

Compile:
```bash
javac program024.java
```

Execute:
```bash
java program024
```

## Author
Ishwari Vijaykumar Surve

## Language
Java 
