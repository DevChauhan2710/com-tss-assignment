package com.tss.model;

public class Tester extends Employee
{
    private String testigTool;

    public Tester(int employeeID, String employeeName, double basicSalary, String testigTool) {
        super(employeeID, employeeName, basicSalary);
        this.testigTool = testigTool;
    }

    public String getTestigTool() {
        return testigTool;
    }

    public void setTestigTool(String testigTool) {
        this.testigTool = testigTool;
    }


    @Override
    public String toString() {
        return "Tester{" +
                super.toString() +  ", " +
                "testigTool=" + testigTool +
                '}';
    }

    public void calculateSalary()
    {
        double bonus = super.getBasicSalary() * 0.10;
        double totalsalary = super.getBasicSalary() + bonus;
        System.out.println("Your Net salary is : " + totalsalary);
    }


}
