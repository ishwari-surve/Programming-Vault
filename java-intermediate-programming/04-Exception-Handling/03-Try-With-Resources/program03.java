

/*
===============================================================================
Program Name    : Try-with-Resources Demonstration
Program Number  : 03
Description     : This program demonstrates automatic resource management
                  using try-with-resources while performing file operations.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

class program023
{
    public static void main(String A[])
    {
        String fileName = "JavaData.txt";

        // Writing data into file
        try(FileWriter fw = new FileWriter(fileName))
        {
            fw.write("Welcome to Java Programming.\n");
            fw.write("Learning Exception Handling.\n");
            fw.write("Understanding Try-with-Resources.");

            System.out.println("Data written successfully.");
        }
        catch(IOException e)
        {
            System.out.println("File Writing Error: " + e.getMessage());
        }

        // Reading data from file
        try(FileReader fr = new FileReader(fileName))
        {
            System.out.println("\n========== FILE CONTENTS ==========");

            int ch;

            while((ch = fr.read()) != -1)
            {
                System.out.print((char)ch);
            }
        }
        catch(IOException e)
        {
            System.out.println("File Reading Error: " + e.getMessage());
        }

        System.out.println("\n\nResource management completed.");
    }
}
