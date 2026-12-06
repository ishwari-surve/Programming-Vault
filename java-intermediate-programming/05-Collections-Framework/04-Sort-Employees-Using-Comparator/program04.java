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
class SalaryComparator implements Comparator<Employee>
{
    @Override
    public int compare(Employee e1, Employee e2)
    {
        return Double.compare(e2.salary, e1.salary);
    }
}
class program028
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        ArrayList<Employee> alist = new ArrayList<>();

        System.out.print("Enter number of employees: ");
        int size = sobj.nextInt();

         sobj.nextLine();

      for(int i = 0; i < size; i++)
        {
          System.out.println("\nEnter Employee " + (i + 1) + " Details:");

          System.out.print("Enter Employee ID: ");
          int id = sobj.nextInt();

          sobj.nextLine();

          System.out.print("Enter Employee Name: ");
          String name = sobj.nextLine();

          System.out.print("Enter Salary: ");
          double salary = sobj.nextDouble();

          sobj.nextLine();

          alist.add(new Employee(id, name, salary));
       }

       System.out.println("\n========== EMPLOYEE DETAILS ==========");

        for(Employee emp : alist)
        {
            emp.Display();
        }

        Collections.sort(alist, new SalaryComparator());

        System.out.println("\n========== EMPLOYEES SORTED BY SALARY ==========");

        for(Employee emp : alist)
        {
            emp.Display();
        }

        sobj.close();
    }
}
