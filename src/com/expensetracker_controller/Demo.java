package com.expensetracker_controller;

import com.expensetracker_controller.ExpenseController;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {

        ExpenseController controller = new ExpenseController();
        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("=== Expense Tracker ===");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. Show Summary");
            System.out.println("4. Show Expenses");
            System.out.println("5. Exit");

            choice = sc.nextInt();

            if (choice == 5) {
                System.out.println("Thank you! 👋");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter income name: ");
                    sc.nextLine(); // buffer clear
                    String inName = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double inAmount = sc.nextDouble();

                    controller.addIncome(inName, inAmount, "Income");
                    break;

                case 2:
                    System.out.print("Enter expense name: ");
                    sc.nextLine(); // buffer clear
                    String exName = sc.nextLine();

                    System.out.print("Enter amount: ");
                    double exAmount = sc.nextDouble();

                    System.out.print("Enter category: ");
                    sc.nextLine();
                    String category = sc.nextLine();

                    controller.addExpense(exName, exAmount, category);
                    break;

                case 3:
                    controller.showSummary();
                    break;

                case 4:
                    controller.showExpenses();
                    break;

                default:
                    System.out.println("Invalid choice 😅");
            }
        }

        sc.close();
    }
}
