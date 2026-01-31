package com.expensetracker_controller;

import com.expensetracker_service.ExpenseService;
import com.expensetracker_model.Transaction;
import java.util.Map;

public class ExpenseController {
    private double monthlyBudget = 0;


    private ExpenseService service = new ExpenseService();

    // Generic method to add any transaction
    public void addTransaction(String name, double amount, String category, String type) {
        service.addTransaction(new Transaction(name, amount, category, type));
        System.out.println("Transaction added: " + name + " - " + amount + " (" + category + ", " + type + ")");
    }

    // Convenience methods
    public void addExpense(String name, double amount, String category) {
        addTransaction(name, amount, category, "EXPENSE");
    }

    public void addIncome(String name, double amount, String category) {
        addTransaction(name, amount, category, "INCOME");
    }



    // Show summary (total income, total expense, balance)
    public void showSummary() {
        System.out.println("Total Income: " + service.getTotalByType("INCOME"));
        System.out.println("Total Expense: " + service.getTotalByType("EXPENSE"));
        System.out.println("Balance: " + service.getBalance());
    }

    // Show all expenses by category (this fixes your showExpenses() call)
    public void showExpenses() {
        showCategoryTotals("EXPENSE");
    }

    // Show all income by category (optional)
    public void showIncome() {
        showCategoryTotals("INCOME");
    }

    // Show category totals (INCOME or EXPENSE)
    public void showCategoryTotals(String type) {
        Map<String, Double> totals = service.getCategoryTotalsByType(type);
        System.out.println(type + " Category Totals:");
        for (String cat : totals.keySet()) {
            System.out.println(cat + ": " + totals.get(cat));
        }
    }

    // Set budget and check if exceeded
    public void setBudget(double budget) {
        service.setBudget(budget);
        if (service.isBudgetExceeded()) {
            System.out.println("Warning! Budget exceeded! 😱");
        } else {
            System.out.println("You are within budget. 🎉");
        }

    }

    // Show highest spending category
    public void showHighestSpendingCategory() {
        String highest = service.getHighestSpendingCategory();
        System.out.println("Highest spending category: " + highest);


    }
}
