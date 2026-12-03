
/*
===============================================================================
Program Name    : ArrayList Operations
Program Number  : 025
Description     : This program demonstrates various ArrayList operations
                  including insertion, retrieval, updating, deletion,
                  searching, and iteration.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

class program025
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        ArrayList<Integer> alist = new ArrayList<>();

       System.out.print("Enter number of elements: ");
        int size = sobj.nextInt();

        System.out.println("Enter array elements:");

        for(int i = 0; i < size; i++)
        {
            alist.add(sobj.nextInt());
        }

        System.out.println("\nOriginal ArrayList: " + alist);

        // Adding an element
        System.out.print("\nEnter element to add: ");
        int element = sobj.nextInt();

        alist.add(element);

        System.out.println("After Addition: " + alist);

        // Updating an element
        System.out.print("\nEnter index to update: ");
        int index = sobj.nextInt();

        if(index >= 0 && index < alist.size())
        {
            System.out.print("Enter new value: ");
            int newValue = sobj.nextInt();

            alist.set(index, newValue);

            System.out.println("After Updating: " + alist);
        }
        else
        {
            System.out.println("Invalid index.");
        }

        // Searching an element
        System.out.print("\nEnter element to search: ");
        int search = sobj.nextInt();

        if(alist.contains(search))
        {
            System.out.println("Element found at index: " + alist.indexOf(search));
        }
        else
        {
            System.out.println("Element not found.");
        }

        // Removing an element
        System.out.print("\nEnter index to remove: ");
        int removeIndex = sobj.nextInt();

        if(removeIndex >= 0 && removeIndex < alist.size())
        {
            alist.remove(removeIndex);
            System.out.println("After Removal: " + alist);
        }
        else
        {
            System.out.println("Invalid index.");
        }

         // Sorting the ArrayList
        Collections.sort(alist);

        System.out.println("\nSorted ArrayList: " + alist);

        // Displaying elements using enhanced for loop
        System.out.println("\nArrayList Elements:");

        for(int num : alist)
        {
            System.out.println(num);
        }

        System.out.println("\nTotal Elements: " + alist.size());

        sobj.close();
    }
}

