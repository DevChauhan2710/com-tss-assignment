package com.tss.model;

public class Burger extends FoodItem
{
    public Burger(String itemName, double price) {
        super(itemName, price);
    }

    public void displayBill()
    {
        double gst = super.getPrice() * 0.02;
        double totalBill = super.getPrice() + gst;
        System.out.println("Your Burger bill is : " + totalBill);
    }
}
