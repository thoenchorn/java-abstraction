public abstract class Payment {
    protected String transactionId;
    protected double amount;

    public Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public void printReceipt() {
        System.out.println("Receipt:");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: $" + amount);
    }

    public abstract void processPayment();
}
