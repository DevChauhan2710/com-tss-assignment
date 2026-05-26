package com.tss.model;

public class Pizza extends FoodItem
{
    public Pizza(String itemName, double price) {
        super(itemName, price);
    }

    public void displayBill()
    {
        double gst = super.getPrice() * 0.05;
        double totalBill = super.getPrice() + gst;
        System.out.println("Your pizza bill is : " + totalBill);
    }
}
