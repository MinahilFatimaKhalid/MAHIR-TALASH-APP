package backend;

public class Payment {
    private double amount;
    private boolean paid;
    private String mode;

    public Payment(double amount) {
        this.amount = amount;
        this.paid = false;
        this.mode = "CASH";
    }

    public void markPaidCash() {
        this.paid = true;
        System.out.println("Payment of Rs." + amount + " received in cash.");
    }

    public boolean isPaid() {
        return paid;
    }
    public double getAmount() {
        return amount;
    }
    public String getMode() {
        return mode;
    }
}
