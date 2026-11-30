
/*
===============================================================================
Program Name    : Rotate Array by K Positions
Program Number  : 04
Description     : This program rotates an integer array to the right by
                  K positions using the reversal algorithm.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class program019
{
    static void Reverse(int arr[], int start, int end)
    {
        while(start < end)
        {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    static void RotateArray(int arr[], int k)
    {
        int n = arr.length;

        if(n == 0)
        {
            return;
        }

        k = k % n;

        Reverse(arr, 0, n - 1);
        Reverse(arr, 0, k - 1);
        Reverse(arr, k, n - 1);
    }

    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = sobj.nextInt();

        if(size <= 0)
        {
            System.out.println("Invalid array size.");
            sobj.close();
            return;
        }

        int arr[] = new int[size];

        System.out.println("Enter array elements:");

        for(int i = 0; i < size; i++)
        {
            arr[i] = sobj.nextInt();
        }

        System.out.print("Enter number of positions to rotate: ");
        int k = sobj.nextInt();

        System.out.println("\nOriginal Array:");

        for(int i = 0; i < size; i++)
        {
            System.out.print(arr[i] + " ");
        }

        RotateArray(arr, k);

        System.out.println("\n\nArray After Rotation:");

        for(int i = 0; i < size; i++)
        {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        sobj.close();
    }
}

