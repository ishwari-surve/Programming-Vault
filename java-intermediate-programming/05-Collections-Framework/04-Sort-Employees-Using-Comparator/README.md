# Program 028 – Sort Employees using Comparator

## Description
This Java program demonstrates sorting custom objects using the Comparator interface from the Java Collections Framework. It creates employee records and sorts them based on salary in descending order.

## Concepts Used
- Collections Framework
- ArrayList
- Comparator Interface
- Custom Object Sorting
- Collections.sort()
- compare() Method
- Generics
- Classes and Objects
- Constructor
- Enhanced for Loop

## Functionality
- Accepts employee details from the user.
- Stores employee objects in an ArrayList.
- Displays employee records before sorting.
- Implements a custom SalaryComparator class.
- Sorts employees based on salary in descending order.
- Displays the sorted employee records.

## Sorting Logic
The Comparator interface is implemented to compare employee salaries.

`Double.compare(e2.salary, e1.salary)` sorts employees from highest salary to lowest salary.

## Program Structure
```text
04-Sort-Employees-Using-Comparator/
│
├── program028.java
└── README.md
```

## How to Run

Compile:
```bash
javac program028.java
```

Execute:
```bash
java program028
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
