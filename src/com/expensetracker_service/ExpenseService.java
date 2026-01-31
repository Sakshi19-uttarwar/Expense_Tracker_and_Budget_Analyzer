package com.expensetracker_service;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import com.expensetracker_model.Transaction;

public class ExpenseService {

    private List<Transaction> transactions = new ArrayList<>();
    private double budgetLimit = 0;

    // Add transaction (income / expense)
    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    // Get total by type
    public double getTotalByType(String type) {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase(type)) total += t.getAmount();
        }
        return total;
    }

    // Get balance
    public double getBalance() {
        return getTotalByType("INCOME") - getTotalByType("EXPENSE");
    }

    // Set budget
    public void setBudget(double budget) {
        this.budgetLimit = budget;
    }

    // Check if budget exceeded
    public boolean isBudgetExceeded() {
        return getTotalByType("EXPENSE") > budgetLimit;
    }

    // Category-wise totals
    public Map<String, Double> getCategoryTotalsByType(String type) {
        Map<String, Double> totals = new HashMap<>();
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase(type)) {
                totals.put(
                        t.getCategory(),
                        totals.getOrDefault(t.getCategory(), 0.0) + t.getAmount()
                );
            }
        }
        return totals;
    }

    // Highest spending category
    public String getHighestSpendingCategory() {
        Map<String, Double> totals = getCategoryTotalsByType("EXPENSE");
        String highest = null;
        double max = 0;
        for (Map.Entry<String, Double> e : totals.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                highest = e.getKey();
            }
        }
        return highest;
    }
}
