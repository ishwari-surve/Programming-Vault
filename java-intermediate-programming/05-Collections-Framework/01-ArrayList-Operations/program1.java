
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
