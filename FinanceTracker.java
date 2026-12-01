import java.util.ArrayList;
import java.util.HashMap;

public class FinanceTracker {
    private ArrayList<Transaction> transactions;

    public FinanceTracker() {
        transactions = new ArrayList<Transaction>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public double getMonthlyIncome(String month) {
        double total = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getMonth().equals(month)
                    && transaction.getType().equals("Income")) {
                total = total + transaction.getAmount();
            }
        }

        return total;
    }

    public double getMonthlyExpenses(String month) {
        double total = 0;

        for (Transaction transaction : transactions) {
            if (transaction.getMonth().equals(month)
                    && transaction.getType().equals("Expense")) {
                total = total + transaction.getAmount();
            }
        }

        return total;
    }

    public double getMonthlyBalance(String month) {
        return getMonthlyIncome(month) - getMonthlyExpenses(month);
    }

    public void printExpenseSummary(String month) {
        HashMap<String, Double> categoryTotals =
                new HashMap<String, Double>();

        for (Transaction transaction : transactions) {
            if (transaction.getMonth().equals(month)
                    && transaction.getType().equals("Expense")) {
                String category = transaction.getCategory();
                double amount = transaction.getAmount();

                if (categoryTotals.containsKey(category)) {
                    double oldTotal = categoryTotals.get(category);
                    categoryTotals.put(category, oldTotal + amount);
                } else {
                    categoryTotals.put(category, amount);
                }
            }
        }

        if (categoryTotals.isEmpty()) {
            System.out.println("No expenses found for " + month + ".");
        } else {
            System.out.println("Expense summary for " + month + ":");

            for (String category : categoryTotals.keySet()) {
                System.out.println(category + ": Rs. "
                        + categoryTotals.get(category));

                for (Transaction transaction : transactions) {
                    if (transaction.getMonth().equals(month)
                            && transaction.getType().equals("Expense")
                            && transaction.getCategory().equals(category)) {
                        System.out.println("  - "
                                + transaction.getDescription()
                                + " (Rs. " + transaction.getAmount() + ")");
                    }
                }
            }
        }
    }
}
