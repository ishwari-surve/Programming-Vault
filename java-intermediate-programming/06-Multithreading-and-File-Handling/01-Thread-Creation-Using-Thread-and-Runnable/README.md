# Program 029 – Thread Creation Using Thread Class and Runnable Interface

## Description
This Java program demonstrates two approaches to creating and executing threads: extending the `Thread` class and implementing the `Runnable` interface.

Both threads execute concurrently and display count values. The `join()` method ensures that the main thread waits until both child threads complete execution.

## Concepts Used
- Multithreading
- Thread class
- Runnable interface
- `run()` method
- `start()` method
- `join()` method
- `Thread.currentThread()`
- `setName()` method
- Exception handling

## Functionality
1. Creates a thread by extending the `Thread` class.
2. Creates another thread by implementing the `Runnable` interface.
3. Assigns names to both threads.
4. Starts both threads using `start()`.
5. Executes both threads concurrently.
6. Uses `join()` to wait for both threads to finish.

## Program Structure
```text
01-Thread-Creation-Using-Thread-and-Runnable/
│
├── program029.java
└── README.md
```

## How to Run

Compile the program:
```bash
javac program029.java
```

Run the program:
```bash
java program029
```

## Author
Ishwari Vijaykumar Surve

## Language
Java
