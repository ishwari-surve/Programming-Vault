
/*
===============================================================================
Program Name    : HashSet to Remove Duplicate Elements
Program Number  : 03
Description     : This program demonstrates HashSet operations and removes
                  duplicate elements from a collection of integers.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.HashSet;
import java.util.Scanner;

class program03
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        HashSet<Integer> hobj = new HashSet<>();

        System.out.print("Enter number of elements: ");
        int size = sobj.nextInt();

        System.out.println("Enter array elements:");

        for(int i = 0; i < size; i++)
        {
            int num = sobj.nextInt();

            if(hobj.add(num))
            {
                System.out.println(num + " inserted successfully.");
            }
            else
            {
                System.out.println(num + " is a duplicate element.");
            }
        }

       System.out.println("\n========== UNIQUE ELEMENTS ==========");

        for(int num : hobj)
        {
            System.out.println(num);
        }

        System.out.print("\nEnter element to search: ");
        int search = sobj.nextInt();

        if(hobj.contains(search))
        {
            System.out.println("Element found in HashSet.");
        }
        else
        {
            System.out.println("Element not found.");
        }

       System.out.print("\nEnter element to remove: ");
        int remove = sobj.nextInt();

      if(hobj.remove(remove))
        {
            System.out.println("Element removed successfully.");
        }
        else
        {
            System.out.println("Element not found.");
        }

       System.out.println("\n========== UPDATED HASHSET ==========");

        for(int num : hobj)
        {
            System.out.println(num);
        }

      System.out.println("\nTotal Unique Elements: " + hobj.size());

        sobj.close();
    }
}
