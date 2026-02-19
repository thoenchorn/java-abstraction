public class BankTransferPayment extends Payment {
    private String bankName;

    public BankTransferPayment(String transactionId, double amount, String bankName) {
        super(transactionId, amount);
        this.bankName = bankName;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing bank transfer (Bank: " + bankName + ")...");
    }
}
