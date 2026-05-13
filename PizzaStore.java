package com.example.pizzastoreapplications;
/**
 * CSC210 Project Version: v1
 * Team members: Ashley, Era & Hannan
 * Title: Pizza Store Application
 */

public class PizzaStore {

    //Login data
    private String[][] loginInfo = {
            {"username", "password"},
            {"Baskin", "199Chambers"}
    };

    //Item names
    private String[] items = {
            "Cheese Pizza",
            "Pepperoni Pizza",
            "Vegetable Pizza",
            "Chicken Pizza"
    };

    //Prices
    private double[] prices = {
            1.99, 2.99, 4.99, 3.99
    };

    //Tax rate
    private final double taxRate = 0.08;

    //Return username
    public String getUsername() {
        return loginInfo[1][0];
    }
    //Return password
    public String getPassword() {
        return loginInfo[1][1];
    }

    //Return item names
    public String[] getItems() {
        return items;
    }

    //Find price by item name
    public double getPrice(String itemName) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].equalsIgnoreCase(itemName)) {
                return prices[i];
            }
        }
        return -1;
    }

    //Calculate cost before tax
    public double calcCost(String itemName, int quantity) {
        return getPrice(itemName) * quantity;
    }

    //Calculate tax
    public double calcTax(double cost) {
        return cost * taxRate;
    }

    //Total cost
    public double calcTotal(double cost) {
        return cost + calcTax(cost);
    }
}