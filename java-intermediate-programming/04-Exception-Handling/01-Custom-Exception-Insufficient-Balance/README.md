# Program 01 – Custom Exception for Insufficient Bank Balance

## Description
This Java program demonstrates user-defined exception handling by creating a custom exception named `InsufficientBalanceException`.

The exception is thrown when a user attempts to withdraw an amount greater than the available bank balance. The exception is handled using try-catch blocks to prevent abnormal program termination.

## Concepts Used
- Exception Handling
- User-Defined Exceptions
- Custom Exception Class
- Checked Exceptions
- try-catch Blocks
- throw Keyword
- throws Keyword
- Inheritance
- Encapsulation
- Constructors

## Functionality
- Creates a custom exception named InsufficientBalanceException.
- Maintains bank account balance using encapsulation.
- Accepts a withdrawal amount from the user.
- Checks whether sufficient balance is available.
- Throws a custom exception when the withdrawal amount exceeds the balance.
- Handles the exception using try-catch.
- Displays the updated account balance.

## Exception Handling
- `throw`: Explicitly throws the custom exception.
- `throws`: Declares the exception that a method may throw.
- `try`: Contains code that may generate an exception.
- `catch`: Handles the generated exception.
- `super()`: Passes the exception message to the parent Exception class.

## Program Structure
```text
01-Custom-Exception-Insufficient-Balance/
│
├── program021.java
└── README.md
```

## How to Run

Compile:
```bash
javac program021.java
```

Execute:
```bash
java program021
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
