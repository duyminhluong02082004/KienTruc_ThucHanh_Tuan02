package payment;

public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();

        paymentService.setPaymentStrategy(new CodPayment());
        paymentService.processPayment(500000);

        paymentService.setPaymentStrategy(new CardPayment());
        paymentService.processPayment(1000000);

        paymentService.setPaymentStrategy(new MomoPayment());
        paymentService.processPayment(750000);
    }
}
