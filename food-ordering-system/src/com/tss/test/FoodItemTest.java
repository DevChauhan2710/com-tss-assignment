package com.tss.test;

import com.tss.model.Burger;
import com.tss.model.Dessert;
import com.tss.model.FoodItem;
import com.tss.model.Pizza;

import java.util.Scanner;

public class FoodItemTest
{
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter number of food items:");
        int numberOfItems = scanner.nextInt();
        FoodItem[] foodItems = new FoodItem[numberOfItems];
        for(int i = 0; i< foodItems.length; i++) {
            FoodItem foodItem;
            System.out.println("chooes FoodItem...");
            System.out.println("chooes 1. pizza");
            System.out.println("chooes 2. Burger");
            System.out.println("chooes 3. Dessert");
            System.out.println("chooes 4 if you want to exit");
            System.out.println("chooes number");

            int choice = scanner.nextInt();
            if (choice == 4) {
                break;
            }

            System.out.println("Enter Item Name:");
            String itemName = scanner.next();

            System.out.println("Enter Price:");
            double price = scanner.nextDouble();

            switch (choice) {

                case 1:
                    foodItems[i] = new Pizza(itemName, price);
                    break;

                case 2:
                    foodItems[i] = new Burger(itemName, price);
                    break;

                case 3:
                    foodItems[i] = new Dessert(itemName, price);
                    break;

                default:
                    System.out.println("Invalid Choice");
                    i--;
            }
        }
        for (FoodItem foodItem : foodItems)
        {
            if(foodItem instanceof Pizza)
            {
                System.out.println("This is pizza");
            }

            if(foodItem instanceof Burger)
            {
                System.out.println("This is burger");
            }

            if(foodItem instanceof Dessert)
            {
                System.out.println("This is dessert");
            }

            foodItem.displayBill();
        }

        System.out.println("Object count is : " + FoodItem.getCountInstance());
    }
}
