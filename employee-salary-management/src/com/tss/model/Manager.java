package com.tss.model;

public class Manager extends Employee
{
    private int teamSize;

    public Manager(int employeeID, String employeeName, double basicSalary, int teamSize) {
        super(employeeID, employeeName, basicSalary);
        this.teamSize = teamSize;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    @Override
    public String toString() {
        return "Manager{" +
                super.toString() +  ", " +
                "teamSize=" + teamSize +
                '}';
    }

    public void calculateSalary()
    {
        double bonus = super.getBasicSalary() * 0.35;
        double totalsalary = super.getBasicSalary() + bonus;
        System.out.println("Your net salary is  : " + totalsalary);
    }
}
