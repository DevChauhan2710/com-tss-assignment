package com.tss.model;

abstract public class Employee
{
    private int employeeID;
    private String employeeName;
    private double basicSalary;
    private static int countInstance = 0;

    public Employee(int employeeID, String employeeName, double basicSalary) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        countInstance++;

    }

    public static int getCountInstance() {
        return countInstance;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    @Override
    public String toString() {
        return "employeeID=" + employeeID +
                ", employeeName='" + employeeName + '\'' +
                ", basicSalary=" + basicSalary;
    }

    abstract public void calculateSalary();

}
