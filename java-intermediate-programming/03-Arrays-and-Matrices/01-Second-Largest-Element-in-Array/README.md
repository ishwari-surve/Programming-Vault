# Program 016 – Find Second Largest Element in an Array

## Description
This Java program finds the second largest distinct element in an integer array without using sorting. It uses a single traversal to identify the largest and second largest elements efficiently.

## Concepts Used
- Arrays
- Array Traversal
- Linear Search
- Conditional Statements
- Loops
- Integer.MIN_VALUE
- Scanner Class

## Functionality
- Accepts the number of array elements from the user.
- Reads integer elements into an array.
- Finds the largest element.
- Finds the second largest distinct element.
- Handles arrays containing fewer than two elements.
- Handles arrays without a second distinct largest element.

## Algorithm
1. Initialize largest and secondLargest with Integer.MIN_VALUE.
2. Traverse the array.
3. If the current element is greater than largest, update both values.
4. Otherwise, if it is greater than secondLargest and different from largest, update secondLargest.
5. Display the result if a second distinct largest element exists.

## Complexity Analysis
- Time Complexity: O(n)
- Space Complexity: O(n) for storing the input array; O(1) auxiliary space.

## Program Structure
```text
01-Second-Largest-Element-in-Array/
│
├── program016.java
└── README.md
```

## How to Run

Compile:
```bash
javac program016.java
```

Execute:
```bash
java program016
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
