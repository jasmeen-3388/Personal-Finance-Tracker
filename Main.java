import java.util.Scanner;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        FinanceTracker tracker = new FinanceTracker();
        runMenu(tracker);
    }

    public static void runMenu(FinanceTracker tracker) {
        int choice;

        do {
            System.out.println();
            System.out.println("=== Personal Finance Tracker ===");
            System.out.println("1. Add income");
            System.out.println("2. Add expense");
            System.out.println("3. View monthly summary");
            System.out.println("4. Exit");

            choice = readInteger("Choose an option: ");

            switch (choice) {
                case 1:
                    addIncome(tracker);
                    break;
                case 2:
                    addExpense(tracker);
                    break;
                case 3:
                    showMonthlySummary(tracker);
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Please choose a number from 1 to 4.");
            }
        } while (choice != 4);
    }
public static void addIncome(FinanceTracker tracker) {
    double amount = readAmount();
    String category = chooseIncomeCategory();
    String month = readMonth();

    Income income = new Income(
        amount, category, month, ""
    );

    tracker.addTransaction(income);

    System.out.println("Income added.");
}

    public static String chooseIncomeCategory() {
        while (true) {
            System.out.println("Choose an income category:");
            System.out.println("1. Salary");
            System.out.println("2. Business");
            System.out.println("3. Freelance");
            System.out.println("4. Investment");
            System.out.println("5. Gift");
            System.out.println("6. Allowance");
            System.out.println("7. Other");

            int choice = readInteger("Enter a category number: ");

            switch (choice) {
                case 1:
                    return "Salary";
                case 2:
                    return "Business";
                case 3:
                    return "Freelance";
                case 4:
                    return "Investment";
                case 5:
                    return "Gift";
                case 6:
                    return "Allowance";
                case 7:
                    return "Other";
                default:
                    System.out.println("Please choose a number from 1 to 7.");
            }
        }
    }

  public static void addExpense(FinanceTracker tracker) {
    double amount = readAmount();
    String category = chooseExpenseCategory();

 String month = readMonth();

  String description = readDescription();

    Expense expense = new Expense(amount, category, month, description);
    tracker.addTransaction(expense);

    System.out.println("Expense added.");
}

public static String chooseExpenseCategory() {
    while (true) {
        System.out.println("Choose an expense category:");
        System.out.println("1. Food");
        System.out.println("2. Transport");
        System.out.println("3. Housing or Rent");
        System.out.println("4. Utilities");
        System.out.println("5. Health");
        System.out.println("6. Education");
        System.out.println("7. Shopping");
        System.out.println("8. Entertainment");
        System.out.println("9. Savings or Debt Payments");
        System.out.println("10. Other");

        int choice = readInteger("Enter a category number: ");

        switch (choice) {
            case 1:
                return "Food";
            case 2:
                return "Transport";
            case 3:
                return "Housing or Rent";
            case 4:
                return "Utilities";
            case 5:
                return "Health";
            case 6:
                return "Education";
            case 7:
                return "Shopping";
            case 8:
                return "Entertainment";
            case 9:
                return "Savings or Debt Payments";
            case 10:
                return "Other";
            default:
                System.out.println("Please choose a number from 1 to 10.");
        }
    }
}

    public static void showMonthlySummary(FinanceTracker tracker) {
        String month = readMonth();

        System.out.println("Income: " + tracker.getMonthlyIncome(month));
        System.out.println("Expenses: " + tracker.getMonthlyExpenses(month));
        System.out.println("Balance: " + tracker.getMonthlyBalance(month));

        tracker.printExpenseSummary(month);
    }

    public static int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

  public static double readAmount() {
    while (true) {
        System.out.print("Enter amount: ");
        String input = scanner.nextLine().trim();

        try {
            double amount = Double.parseDouble(input);

            if (Double.isFinite(amount) && amount > 0) {
                return amount;
            } else {
                System.out.println(
                    "Amount must be a positive number."
                );
            }

        } catch (NumberFormatException exception) {
            System.out.println(
                "Invalid input! Please enter a valid amount."
            );
        }
    }
}
public static String readMonth() {
    while (true) {
        System.out.print("Enter month (YYYY-MM): ");
        String month = scanner.nextLine().trim();

        try {
            if (!month.matches("\\d{4}-\\d{2}")) {
                throw new DateTimeParseException(
                    "Invalid format", month, 0
                );
            }

            YearMonth.parse(month);
            return month;

        } catch (DateTimeParseException exception) {
            System.out.println(
                "Invalid month! Please enter in YYYY-MM format."
            );
        }
    }
}
public static String readDescription() {
    while (true) {
        System.out.print("Enter a description: ");
        String description = scanner.nextLine().trim();

        if (!description.isEmpty()) {
            return description;
        } else {
            System.out.println(
                "Description cannot be empty!"
            );
        }
    }
}
}
