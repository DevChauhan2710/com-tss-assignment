package com.tss.model;

abstract public class FoodItem
{
    private String itemName;
    private double price;
    private static int countInstance;

    public FoodItem(String itemName, double price) {
        this.itemName = itemName;
        this.price = price;
        countInstance++;
    }

    public static int getCountInstance() {
        return countInstance;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    @Override
    public String toString() {
        return "FoodItem{" +
                "itemName='" + itemName + '\'' +
                ", price=" + price +
                '}';
    }

    abstract public void displayBill();



}
