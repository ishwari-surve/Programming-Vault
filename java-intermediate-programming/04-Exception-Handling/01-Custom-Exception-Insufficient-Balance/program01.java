
/*
===============================================================================
Program Name    : Custom Exception for Insufficient Bank Balance
Program Number  : 01
Description     : This program demonstrates custom exception handling
                  by creating InsufficientBalanceException when a
                  withdrawal amount exceeds the available balance.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/

import java.util.Scanner;

class InsufficientBalanceException extends Exception
{
    InsufficientBalanceException(String message)
    {
        super(message);
    }
}

class BankAccount
{
    private double balance;

    BankAccount(double balance)
    {
        this.balance = balance;
    }

    void Deposit(double amount)
    {
        if(amount > 0)
        {
            balance = balance + amount;
            System.out.println("Amount deposited successfully.");
        }
        else
        {
            System.out.println("Invalid deposit amount.");
        }
    }

    void Withdraw(double amount) throws InsufficientBalanceException
    {
        if(amount > balance)
        {
            throw new InsufficientBalanceException(
                "Insufficient balance! Available balance: " + balance
            );
        }

        if(amount <= 0)
        {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        balance = balance - amount;

        System.out.println("Withdrawal successful.");
    }

    void DisplayBalance()
    {
        System.out.println("Current Balance: " + balance);
    }
}

class program021
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        BankAccount bobj = new BankAccount(5000);

        bobj.DisplayBalance();

        System.out.print("\nEnter amount to withdraw: ");
        double amount = sobj.nextDouble();

        try
        {
            bobj.Withdraw(amount);
        }
        catch(InsufficientBalanceException e)
        {
            System.out.println("Exception Caught: " + e.getMessage());
        }

        System.out.println("\n========== ACCOUNT DETAILS ==========");

        bobj.DisplayBalance();

        sobj.close();
    }
}

