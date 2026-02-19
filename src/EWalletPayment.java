public class EWalletPayment extends Payment {
    private String phoneNumber;

    public EWalletPayment(String transactionId, double amount, String phoneNumber) {
        super(transactionId, amount);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing e-wallet payment (Phone: " + phoneNumber + ")...");
    }
}
