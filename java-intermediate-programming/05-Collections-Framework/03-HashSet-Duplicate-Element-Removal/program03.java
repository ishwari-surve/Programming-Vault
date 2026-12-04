/*
===============================================================================
Program Name    : HashSet to Remove Duplicate Elements
Program Number  : 027
Description     : This program demonstrates HashSet operations and removes
                  duplicate elements from a collection of integers.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.HashSet;
import java.util.Scanner;

class program027
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        HashSet<Integer> hobj = new HashSet<>();

        System.out.print("Enter number of elements: ");
        int size = sobj.nextInt();

        System.out.println("Enter array elements:");
