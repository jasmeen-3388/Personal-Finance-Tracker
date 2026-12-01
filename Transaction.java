public abstract class Transaction {
    private double amount;
    private String category;
    private String month;
    private String description;

    public Transaction(double amount, String category,
                       String month, String description) {
        this.amount = amount;
        this.category = category;
        this.month = month;
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getMonth() {
        return month;
    }

    public String getDescription() {
        return description;
    }

    public abstract String getType();
}
