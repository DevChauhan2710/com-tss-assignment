package com.tss.model;

public class Developer extends Employee
{
    private String programmingLanguage;

    public Developer(int employeeID, String employeeName, double basicSalary, String programmingLanguage) {
        super(employeeID, employeeName, basicSalary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public String toString() {
        return "Developer{" +
                super.toString() +  ", " +
                "programmingLanguage=" + programmingLanguage +
                '}';
    }



    public void calculateSalary()
    {
        double bonus = super.getBasicSalary() * 0.20;
        double totalsalary = super.getBasicSalary() + bonus;
        System.out.println("Your net salary is : " + totalsalary);
    }
}
