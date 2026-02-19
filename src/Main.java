import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();

        payments.add(new CreditCardPayment("TXN1001", 150.50, "1234-5678-9012-3456"));
        payments.add(new EWalletPayment("TXN1002", 45.00, "012-345-6789"));
        payments.add(new BankTransferPayment("TXN1003", 1200.00, "Global Bank Corp"));

        for (Payment payment : payments) {
            payment.processPayment();
            payment.printReceipt();
            System.out.println("----------------------------");
        }
    }
}
