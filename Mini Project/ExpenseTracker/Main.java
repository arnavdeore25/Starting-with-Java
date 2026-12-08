import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while (true) {

            System.out.println("\n================================");
            System.out.println("       PERSONAL EXPENSE TRACKER");
            System.out.println("================================");

            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total Expenses");
            System.out.println("6. Expenses by Category");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Enter a number from 1 to 7.");
                continue;
            }

            switch (choice) {

                case 1:
                    manager.addExpense(sc);
                    break;

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    manager.searchExpense(sc);
                    break;

                case 4:
                    manager.deleteExpense(sc);
                    break;

                case 5:
                    manager.calculateTotal();
                    break;

                case 6:
                    manager.expensesByCategory(sc);
                    break;

                case 7:
                    System.out.println("Thank you for using Expense Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

class ExpenseManager {
    private final List<Expense> expenses = new ArrayList<>();
    private int nextId = 1;

    void addExpense(Scanner sc) {
        System.out.print("Enter amount: ");
        try {
            double amount = Double.parseDouble(sc.nextLine().trim());
            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
                return;
            }
            System.out.print("Enter category: ");
            String category = sc.nextLine().trim();
            System.out.print("Enter description: ");
            String description = sc.nextLine().trim();
            expenses.add(new Expense(nextId++, amount, category, description));
            System.out.println("Expense added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
        }
    }

    void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        for (Expense expense : expenses) {
            System.out.println(expense);
        }
    }

    void searchExpense(Scanner sc) {
        System.out.print("Enter a category or description to search: ");
        String query = sc.nextLine().trim().toLowerCase(Locale.ROOT);
        boolean found = false;
        for (Expense expense : expenses) {
            if (expense.category.toLowerCase(Locale.ROOT).contains(query)
                    || expense.description.toLowerCase(Locale.ROOT).contains(query)) {
                System.out.println(expense);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching expenses found.");
        }
    }

    void deleteExpense(Scanner sc) {
        System.out.print("Enter expense ID to delete: ");
        try {
            int id = Integer.parseInt(sc.nextLine().trim());
            boolean removed = expenses.removeIf(expense -> expense.id == id);
            System.out.println(removed ? "Expense deleted." : "Expense not found.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid expense ID.");
        }
    }

    void calculateTotal() {
        double total = 0;
        for (Expense expense : expenses) {
            total += expense.amount;
        }
        System.out.printf("Total expenses: %.2f%n", total);
    }

    void expensesByCategory(Scanner sc) {
        System.out.print("Enter category: ");
        String category = sc.nextLine().trim();
        double total = 0;
        boolean found = false;
        for (Expense expense : expenses) {
            if (expense.category.equalsIgnoreCase(category)) {
                System.out.println(expense);
                total += expense.amount;
                found = true;
            }
        }
        if (found) {
            System.out.printf("Category total: %.2f%n", total);
        } else {
            System.out.println("No expenses found in that category.");
        }
    }

    private static class Expense {
        private final int id;
        private final double amount;
        private final String category;
        private final String description;

        private Expense(int id, double amount, String category, String description) {
            this.id = id;
            this.amount = amount;
            this.category = category;
            this.description = description;
        }

        @Override
        public String toString() {
            return String.format(Locale.ROOT, "ID: %d | Amount: %.2f | Category: %s | Description: %s",
                    id, amount, category, description);
        }
    }
}
