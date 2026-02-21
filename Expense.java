import java.time.LocalDate;

public class Expense {

    private String title;
    private double amount;
    private String category;
    private LocalDate date;

    public Expense(String title, double amount, String category) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = LocalDate.now();
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               ", Amount: ₹" + amount +
               ", Category: " + category +
               ", Date: " + date;
    }
}