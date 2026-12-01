
/*
===============================================================================
Program Name    : Multiple Catch Blocks Demonstration
Program Number  : 02
Description     : This program demonstrates handling multiple exceptions
                  using separate catch blocks in Java.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class program022
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        try
        {
            System.out.print("Enter first number: ");
            int num1 = sobj.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sobj.nextInt();

            int result = num1 / num2;

            System.out.println("Division Result: " + result);

            int arr[] = {10, 20, 30, 40, 50};

            System.out.print("\nEnter array index: ");
            int index = sobj.nextInt();

            System.out.println("Array Element: " + arr[index]);

            sobj.nextLine();

            System.out.print("\nEnter a numeric string: ");
            String str = sobj.nextLine();

            int value = Integer.parseInt(str);

            System.out.println("Converted Integer: " + value);
        }
        catch(ArithmeticException e)
        {
            System.out.println("Arithmetic Exception: Division by zero is not allowed.");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array Exception: Invalid array index.");
        }
        catch(NumberFormatException e)
        {
            System.out.println("Number Format Exception: Invalid numeric string.");
        }
        finally
        {
            System.out.println("\nException handling execution completed.");
            sobj.close();
        }
    }
}
