public class PaymentService {

    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
            return;
        }

        System.out.println("Payment of " + amount + " completed.");
    }
}