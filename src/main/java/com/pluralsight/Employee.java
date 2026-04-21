package com.pluralsight;

public class Employee
{
    private int iD;
    private String name;
    private double hoursWorked;
    private double payRate;
    private double grossPay;

    public Employee(int iD, String name, double hoursWorked, double payRate)
    {
        this.iD = iD;
        this.name = name;
        this.hoursWorked = hoursWorked;
        this.payRate = payRate;

        grossPay = this.hoursWorked * this.payRate;
    }

    public int getID() {return iD;}
    public String getName() {return name;}
    public double getHoursWorked() {return hoursWorked;}
    public double getPayRate() {return payRate;}
    public double getGrossPay() {return grossPay;}


}