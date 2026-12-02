# Program 03 – Try-with-Resources Demonstration

## Description
This Java program demonstrates the try-with-resources feature for automatic resource management. It uses FileWriter and FileReader to write data into a file and read its contents. Resources are automatically closed when the try block finishes execution.

## Concepts Used
- Exception Handling
- Try-with-Resources
- File Handling
- FileWriter
- FileReader
- IOException
- Automatic Resource Management
- Character Streams

## Functionality
- Creates a text file named JavaData.txt.
- Writes multiple lines of text into the file.
- Reads the contents of the file.
- Displays the file contents on the console.
- Handles file-related exceptions using catch blocks.
- Automatically closes file resources without explicitly calling close().

## Program Structure
```text
03-Try-With-Resources/
│
├── program023.java
└── README.md
```

## How to Run

Compile:
```bash
javac program023.java
```

Execute:
```bash
java program023
```

## Output File
The program creates JavaData.txt in the current working directory when file writing succeeds.

## Author
Ishwari Vijaykumar Surve

## Language
Java
