package com.expensetracker_model;

public class Expense {
    private String name;
    private double amount;
    private String category;  // new field

    // Constructor
    public Expense(String name, double amount, String category) {
        this.name = name;
        this.amount = amount;
        this.category = category;
    }

    // Getters
    public String getName() { return name; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return name + " - " + amount + " (" + category + ")";
    }
}
