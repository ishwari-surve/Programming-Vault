
/*
===============================================================================
Program Name    : Thread Creation Using Thread Class and Runnable Interface
Program Number  : 01
Description     : Demonstrates two ways of creating threads in Java:
                  extending the Thread class and implementing Runnable.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

// Method 1: Creating a thread by extending Thread class
class MyThread extends Thread {
   public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                Thread.currentThread().getName()
                + " - Count: " + i
            );
        }
    }
}

// Method 2: Creating a thread by implementing Runnable interface
class MyRunnable implements Runnable {
  public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(
                Thread.currentThread().getName()
                + " - Count: " + i
            );
        }
    }
}

class program029 {
   public static void main(String[] args) {

     // Creating thread using Thread class
     MyThread thread1 = new MyThread();
     thread1.setName("Thread-Class");

     // Creating thread using Runnable interface
     MyRunnable task = new MyRunnable();
     Thread thread2 = new Thread(task);
     thread2.setName("Runnable-Thread");

     // Starting both threads
        thread1.start();
        thread2.start();

        // Waiting for both threads to finish
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread execution interrupted.");
            Thread.currentThread().interrupt();
        }

        System.out.println("Main thread completed.");
    }
}
