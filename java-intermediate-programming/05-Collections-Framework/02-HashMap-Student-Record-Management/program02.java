/*
===============================================================================
Program Name    : HashMap for Student Record Management
Program Number  : 026
Description     : This program manages student records using HashMap.
                  It demonstrates insertion, retrieval, updating,
                  searching, and deletion of student records.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class program02
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        HashMap<Integer, String> hobj = new HashMap<>();

        System.out.print("Enter number of students: ");
        int size = sobj.nextInt();

        sobj.nextLine();

        for(int i = 0; i < size; i++)
        {
            System.out.println("\nEnter Student " + (i + 1) + " Details:");

            System.out.print("Enter Student ID: ");
            int id = sobj.nextInt();

            sobj.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sobj.nextLine();

            hobj.put(id, name);
        }
