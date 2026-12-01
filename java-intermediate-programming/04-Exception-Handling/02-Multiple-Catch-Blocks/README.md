# Program 02 – Multiple Catch Blocks Demonstration

## Description
This Java program demonstrates multiple catch blocks to handle different types of exceptions independently. It handles ArithmeticException, ArrayIndexOutOfBoundsException, and NumberFormatException using separate catch blocks.

## Concepts Used
- Exception Handling
- Multiple Catch Blocks
- try-catch-finally
- ArithmeticException
- ArrayIndexOutOfBoundsException
- NumberFormatException
- Integer.parseInt()
- Scanner Class

## Functionality
- Accepts two integers and performs division.
- Handles division by zero using ArithmeticException.
- Accesses an array element using a user-provided index.
- Handles invalid array indexes.
- Converts a numeric string into an integer.
- Handles invalid string-to-integer conversions.
- Uses the finally block to execute cleanup operations.

## Exception Handling
- `try`: Contains statements that may generate exceptions.
- `catch`: Handles specific exceptions.
- `finally`: Executes cleanup code regardless of whether an exception occurs.

## Program Structure
```text
02-Multiple-Catch-Blocks/
│
├── program022.java
└── README.md
```

## How to Run

Compile:
```bash
javac program022.java
```

Execute:
```bash
java program022
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
