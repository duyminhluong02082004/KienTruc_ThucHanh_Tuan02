package payment;

public class CardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán bằng thẻ với số tiền: " + amount);
    }
}
