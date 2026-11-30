# Program 05 – Matrix Multiplication

## Description
This Java program performs multiplication of two matrices using two-dimensional arrays and nested loops. It checks whether the multiplication is valid by verifying that the number of columns in the first matrix equals the number of rows in the second matrix.

## Concepts Used
- Two-Dimensional Arrays
- Matrix Operations
- Nested Loops
- Array Traversal
- Conditional Statements
- Scanner Class
- Arithmetic Operations

## Functionality
- Accepts dimensions of two matrices.
- Validates matrix dimensions.
- Checks whether matrix multiplication is possible.
- Accepts elements of both matrices.
- Performs matrix multiplication using three nested loops.
- Displays both input matrices and the resultant matrix.

## Algorithm
1. Read the dimensions of both matrices.
2. Check whether the first matrix's column count equals the second matrix's row count.
3. Accept elements of both matrices.
4. Initialize the resultant matrix with zeros.
5. Multiply corresponding elements using three nested loops.
6. Store the calculated values in the resultant matrix.
7. Display the resultant matrix.

## Complexity Analysis
- Time Complexity: O(r1 × c1 × c2)
- Space Complexity: O(r1 × c1 + r2 × c2 + r1 × c2)

## Program Structure
```text
05-Matrix-Multiplication/
│
├── program020.java
└── README.md
```

## How to Run

Compile:
```bash
javac program020.java
```

Execute:
```bash
java program020
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
