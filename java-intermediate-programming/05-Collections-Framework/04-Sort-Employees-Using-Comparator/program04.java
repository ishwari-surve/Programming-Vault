/*
===============================================================================
Program Name    : Sort Employees using Comparator
Program Number  : 028
Description     : This program demonstrates sorting employee objects
                  based on salary using the Comparator interface.

Language        : Java
Author          : Ishwari Vijaykumar Surve
===============================================================================
*/
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Employee
{
    int employeeId;
    String employeeName;
    double salary;

    Employee(int employeeId, String employeeName, double salary)
    {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }
    void Display()
    {
        System.out.println("ID: " + employeeId
                           + " | Name: " + employeeName
                           + " | Salary: " + salary);
    }
}
