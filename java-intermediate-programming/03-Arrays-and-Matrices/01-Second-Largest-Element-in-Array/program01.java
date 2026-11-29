
/*
===============================================================================
Program Name    : Find Second Largest Element in an Array
Program Number  : 01
Description     : This program finds the second largest distinct element
                  in an array without using sorting.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class program01
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = sobj.nextInt();

        if(size < 2)
        {
            System.out.println("At least two elements are required.");
            sobj.close();
            return;
        }

        int arr[] = new int[size];

        System.out.println("Enter array elements:");

        for(int i = 0; i < size; i++)
        {
            arr[i] = sobj.nextInt();
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i < size; i++)
        {
            if(arr[i] > largest)
            {
                secondLargest = largest;
                largest = arr[i];
            }
            else if(arr[i] > secondLargest && arr[i] != largest)
            {
                secondLargest = arr[i];
            }
        }

        if(secondLargest == Integer.MIN_VALUE)
        {
            System.out.println("Second largest distinct element does not exist.");
        }
        else
        {
            System.out.println("Largest Element        : " + largest);
            System.out.println("Second Largest Element : " + secondLargest);
        }

        sobj.close();
    }
}

