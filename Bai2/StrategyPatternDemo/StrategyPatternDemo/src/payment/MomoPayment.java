package payment;

public class MomoPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng Momo với số tiền: " + amount);
    }
}
