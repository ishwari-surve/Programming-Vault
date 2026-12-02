
/*
===============================================================================
Program Name    : User-Defined Exception for Invalid Age
Program Number  : 04
Description     : This program demonstrates custom exception handling
                  by validating age using InvalidAgeException.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class InvalidAgeException extends Exception
{
    InvalidAgeException(String message)
    {
        super(message);
    }
}

class AgeValidator
{
    void ValidateAge(int age) throws InvalidAgeException
    {
        if(age < 0)
        {
            throw new InvalidAgeException("Age cannot be negative.");
        }

        if(age < 18)
        {
            throw new InvalidAgeException(
                "You are not eligible. Minimum age required is 18."
            );
        }

        System.out.println("Age validation successful.");
        System.out.println("You are eligible.");
    }
}

class program024
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sobj.nextInt();

        AgeValidator aobj = new AgeValidator();

        try
        {
            aobj.ValidateAge(age);
        }
        catch(InvalidAgeException e)
        {
            System.out.println("Exception Caught: " + e.getMessage());
        }
        finally
        {
            System.out.println("Age validation process completed.");
            sobj.close();
        }
    }
}

