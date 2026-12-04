
/*
===============================================================================
Program Name    : HashMap for Student Record Management
Program Number  : 02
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
        System.out.println("\n========== STUDENT RECORDS ==========");

        for(Map.Entry<Integer, String> entry : hobj.entrySet())
        {
            System.out.println("ID: " + entry.getKey()
                               + " | Name: " + entry.getValue());
        }

        // Searching a student
        System.out.print("\nEnter Student ID to search: ");
        int searchId = sobj.nextInt();

        if(hobj.containsKey(searchId))
        {
            System.out.println("Student Found: " + hobj.get(searchId));
        }
        else
        {
            System.out.println("Student Record Not Found.");
        }

        // Removing a student record
        System.out.print("\nEnter Student ID to remove: ");
        int removeId = sobj.nextInt();

        if(hobj.containsKey(removeId))
        {
            hobj.remove(removeId);

            System.out.println("Student Record Deleted Successfully.");
        }
        else
        {
            System.out.println("Student Record Not Found.");
        }
      
        System.out.println("\n========== UPDATED STUDENT RECORDS ==========");

        for(Map.Entry<Integer, String> entry : hobj.entrySet())
        {
            System.out.println("ID: " + entry.getKey()
                               + " | Name: " + entry.getValue());
        }

        System.out.println("\nTotal Students: " + hobj.size());

        sobj.close();
    }
}
