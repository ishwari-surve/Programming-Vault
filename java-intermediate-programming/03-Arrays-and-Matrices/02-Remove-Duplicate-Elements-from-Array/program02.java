
/*
===============================================================================
Program Name    : Remove Duplicate Elements from an Array
Program Number  : 02
Description     : This program removes duplicate elements from an integer
                  array using LinkedHashSet while preserving insertion order.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;
import java.util.LinkedHashSet;

class program02
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = sobj.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter array elements:");

        for(int i = 0; i < size; i++)
        {
            arr[i] = sobj.nextInt();
        }

        LinkedHashSet<Integer> hobj = new LinkedHashSet<>();

        for(int i = 0; i < size; i++)
        {
            hobj.add(arr[i]);
        }

        System.out.println("\nOriginal Array:");

        for(int i = 0; i < size; i++)
        {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\n\nArray After Removing Duplicates:");

        for(int num : hobj)
        {
            System.out.print(num + " ");
        }

        System.out.println();

        sobj.close();
    }
}

