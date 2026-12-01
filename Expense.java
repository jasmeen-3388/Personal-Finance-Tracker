public class Expense extends Transaction {
    public Expense(double amount, String category,
                   String month, String description) {
        super(amount, category, month, description);
    }

    @Override
    public String getType() {
        return "Expense";
    }
}
