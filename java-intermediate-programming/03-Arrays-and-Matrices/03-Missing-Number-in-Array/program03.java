
/*
===============================================================================
Program Name    : Find Missing Number in an Array
Program Number  : 03
Description     : This program finds the missing number from an array
                  containing distinct numbers from 1 to N using the
                  mathematical sum formula.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class program018
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.print("Enter the value of N: ");
        int n = sobj.nextInt();

        if(n < 1)
        {
            System.out.println("Invalid input.");
            sobj.close();
            return;
        }

        int arr[] = new int[n - 1];

        System.out.println("Enter " + (n - 1) + " distinct numbers:");

        long actualSum = 0;

        for(int i = 0; i < arr.length; i++)
        {
            arr[i] = sobj.nextInt();

            if(arr[i] < 1 || arr[i] > n)
            {
                System.out.println("Invalid element. Enter numbers between 1 and " + n);
                sobj.close();
                return;
            }

            for(int j = 0; j < i; j++)
            {
                if(arr[i] == arr[j])
                {
                    System.out.println("Duplicate elements are not allowed.");
                    sobj.close();
                    return;
                }
            }

            actualSum = actualSum + arr[i];
        }

        long expectedSum = (long)n * (n + 1) / 2;

        long missingNumber = expectedSum - actualSum;

        System.out.println("Missing Number: " + missingNumber);

        sobj.close();
    }
}

