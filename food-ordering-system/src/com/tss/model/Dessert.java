package com.tss.model;

public class Dessert extends FoodItem
{
    public Dessert(String itemName, double price) {
        super(itemName, price);
    }

    public void displayBill()
    {
        double gst = super.getPrice() * 0.08;
        double totalBill = super.getPrice() + gst;
        System.out.println("Your Dessert bill is : " + totalBill);
    }
}
