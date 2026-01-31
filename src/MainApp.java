

import com.expensetracker_controller.ExpenseController; // Import your controller

public class MainApp {
    public static void main(String[] args) {
        ExpenseController controller = new ExpenseController(); // Create controller object

        // Add income
        controller.addIncome("Salary", 5000, "Income");

        // Add expenses
        controller.addExpense("Pizza", 500, "Food");
        controller.addExpense("Movie", 300, "Entertainment");
        controller.addExpense("Rent", 1500, "Housing");

        // Show summary
        System.out.println("\n---- Summary ----");
        controller.showSummary();

        // Show category totals
        System.out.println("\n---- Category Totals ----");
        controller.showCategoryTotals("EXPENSE");

        // Set budget
        System.out.println("\n---- Budget Check ----");
        controller.setBudget(2000);

        // Show highest spending category
        System.out.println("\n---- Highest Spending Category ----");
        controller.showHighestSpendingCategory();
    }
}
