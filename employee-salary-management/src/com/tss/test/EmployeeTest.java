package com.tss.test;

import com.tss.model.Developer;
import com.tss.model.Employee;
import com.tss.model.Manager;
import com.tss.model.Tester;

import java.util.Scanner;

public class EmployeeTest
{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of employee you want to store");
        int numberOfEmployee = scanner.nextInt();
        Employee[] employees = new Employee[numberOfEmployee];
        int index =0;
        for(int i = 0; i< employees.length; i++)
        {
            Employee employee;
            System.out.println("chooes 1 if you are Developer");
            System.out.println("chooes 2 if you are Tester");
            System.out.println("chooes 3 if you are Manager");
            System.out.println("chooes 4 if you want to exit");
            System.out.println("chooes number");
            int choice = scanner.nextInt();
            System.out.println("Enter your employeeID : ");
            int empployeeID = scanner.nextInt();
            System.out.println("Enter Your Name : ");
            String employeeName = scanner.next();
            System.out.println("Enter your basicSalary");
            double basicSalary = scanner.nextDouble();
            switch (choice)
            {
                case 1 :
                    System.out.println("Enter programmingLanguage/TestingTools");
                    String specialization1 = scanner.next();
                    employee= new Developer(empployeeID,employeeName, basicSalary, specialization1);
                    employees[index] =employee;
                    index++;
                    break;

                case 2 :
                    System.out.println("Enter programmingLanguage/TestingTools");
                    String specialization2 = scanner.next();
                    employee= new Tester(empployeeID,employeeName, basicSalary, specialization2);
                    employees[index] =employee;
                    index++;
                    break;

                case 3 :
                    System.out.println("Enter Your TeamSize");
                    int teamSize = scanner.nextInt();
                    employee= new Manager(empployeeID,employeeName, basicSalary, teamSize);
                    employees[index] =employee;
                    index++;
                    break;

                case 4 :
                    System.out.println("Exit");
                    break;

                default:
                    return;
            }
        }
        for (Employee employee : employees)
        {
            if(employee instanceof Developer)
            {
                System.out.println("This is Developer");
            }

            if(employee instanceof Tester)
            {
                System.out.println("This is Tester");
            }

            if(employee instanceof Manager)
            {
                System.out.println("This is Manager");
            }

            employee.calculateSalary();
        }

        System.out.println("Object count is : " + Employee.getCountInstance());
    }
}
