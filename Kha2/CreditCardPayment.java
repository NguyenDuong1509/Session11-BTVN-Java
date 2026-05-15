package Ss11Rikke;

public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(Double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng thẻ!");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền vào thẻ");
    }
}
