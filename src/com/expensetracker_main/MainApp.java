package com.expensetracker_main;

import com.expensetracker_controller.ExpenseController;

public class MainApp {
    public static void main(String[] args) {
        ExpenseController controller = new ExpenseController();

        // Add income
        controller.addTransaction("Salary", 5000, "Income", "INCOME");

        // Add expenses
        controller.addTransaction("Pizza", 500, "Food", "EXPENSE");
        controller.addTransaction("Movie", 300, "Entertainment", "EXPENSE");

        // Show summary
        controller.showSummary();

        // Show category totals
        controller.showCategoryTotals("EXPENSE");

        // Check budget
        controller.setBudget(700);

        // Show highest spending category
        controller.showHighestSpendingCategory();
    }
}
