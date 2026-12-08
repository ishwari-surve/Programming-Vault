
/*
===============================================================================
Program Name    : File Reading and Writing Using BufferedReader and BufferedWriter
Program Number  : 02
Description     : Demonstrates writing data to a text file using BufferedWriter
                  and reading data using BufferedReader.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class program02 {
    public static void main(String[] args) {

      String fileName = "program030.txt";

      // Writing data into the file
      try (BufferedWriter writer =
                 new BufferedWriter(new FileWriter(fileName))) {

        writer.write("Java File Handling");
        writer.newLine();
        writer.write("Using BufferedReader and BufferedWriter");
        writer.newLine();
        writer.write("File operations in Java.");


       System.out.println("Data written successfully.");

        } catch (IOException e) {
            System.out.println("Error while writing file: " + e.getMessage());
        }

      // Reading data from the file
      try (BufferedReader reader =
                 new BufferedReader(new FileReader(fileName))) {
        String line;

            System.out.println("\nFile Contents:");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
         } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}

