public class Income extends Transaction {
    public Income(double amount, String category,
                  String month, String description) {
        super(amount, category, month, description);
    }

    @Override
    public String getType() {
        return "Income";
    }
}
