package payment;

public class CodPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán COD với số tiền: " + amount);
    }
}
