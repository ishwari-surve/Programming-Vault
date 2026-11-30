
/*
===============================================================================
Program Name    : Matrix Multiplication
Program Number  : 05
Description     : This program performs multiplication of two matrices
                  using two-dimensional arrays and nested loops.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class program020
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.print("Enter rows of first matrix: ");
        int row1 = sobj.nextInt();

        System.out.print("Enter columns of first matrix: ");
        int col1 = sobj.nextInt();

        System.out.print("Enter rows of second matrix: ");
        int row2 = sobj.nextInt();

        System.out.print("Enter columns of second matrix: ");
        int col2 = sobj.nextInt();

        if(row1 <= 0 || col1 <= 0 || row2 <= 0 || col2 <= 0)
        {
            System.out.println("Invalid matrix dimensions.");
            sobj.close();
            return;
        }

        if(col1 != row2)
        {
            System.out.println("Matrix multiplication is not possible.");
            sobj.close();
            return;
        }

        int mat1[][] = new int[row1][col1];
        int mat2[][] = new int[row2][col2];
        int result[][] = new int[row1][col2];

        System.out.println("Enter elements of first matrix:");

        for(int i = 0; i < row1; i++)
        {
            for(int j = 0; j < col1; j++)
            {
                mat1[i][j] = sobj.nextInt();
            }
        }

        System.out.println("Enter elements of second matrix:");

        for(int i = 0; i < row2; i++)
        {
            for(int j = 0; j < col2; j++)
            {
                mat2[i][j] = sobj.nextInt();
            }
        }

        for(int i = 0; i < row1; i++)
        {
            for(int j = 0; j < col2; j++)
            {
                for(int k = 0; k < col1; k++)
                {
                    result[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }

        System.out.println("\nFirst Matrix:");

        for(int i = 0; i < row1; i++)
        {
            for(int j = 0; j < col1; j++)
            {
                System.out.print(mat1[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nSecond Matrix:");

        for(int i = 0; i < row2; i++)
        {
            for(int j = 0; j < col2; j++)
            {
                System.out.print(mat2[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nResultant Matrix:");

        for(int i = 0; i < row1; i++)
        {
            for(int j = 0; j < col2; j++)
            {
                System.out.print(result[i][j] + "\t");
            }
            System.out.println();
        }

        sobj.close();
    }
}

