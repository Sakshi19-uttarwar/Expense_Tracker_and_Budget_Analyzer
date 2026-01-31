package com.expensetracker_model;

public class Transaction {
    private String name;
    private double amount;
    private String category;
    private String type; // INCOME / EXPENSE

    public Transaction(String name, double amount, String category, String type) {
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.type = type;
    }

    public String getName() { return name; }
    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getType() { return type; }

    @Override
    public String toString() {
        return name + " - " + amount + " (" + category + ", " + type + ")";
    }
}
