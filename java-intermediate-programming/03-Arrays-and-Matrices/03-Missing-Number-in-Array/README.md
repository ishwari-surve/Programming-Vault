# Program 03 – Find Missing Number in an Array

## Description
This Java program finds the missing number from an array containing distinct integers in the range 1 to N. It uses the mathematical sum formula to calculate the expected sum and subtracts the actual array sum to identify the missing number.

## Concepts Used
- Arrays
- Array Traversal
- Mathematical Formulas
- Arithmetic Operations
- Nested Loops
- Conditional Statements
- Scanner Class

## Functionality
- Accepts the value of N from the user.
- Reads N-1 distinct array elements.
- Validates the input range.
- Checks for duplicate elements.
- Calculates the expected sum using N * (N + 1) / 2.
- Calculates the actual sum of array elements.
- Finds and displays the missing number.

## Algorithm
1. Read the value of N.
2. Accept N-1 distinct elements.
3. Calculate the expected sum of numbers from 1 to N.
4. Calculate the actual sum of array elements.
5. Subtract the actual sum from the expected sum.
6. Display the missing number.

## Complexity Analysis
- Time Complexity: O(n²) due to duplicate validation.
- Space Complexity: O(n) for storing the array.

## Program Structure
```text
03-Missing-Number-in-Array/
│
├── program018.java
└── README.md
```

## How to Run

Compile:
```bash
javac program018.java
```

Execute:
```bash
java program018
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
