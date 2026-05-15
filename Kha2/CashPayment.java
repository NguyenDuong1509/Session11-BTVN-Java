package Ss11Rikke;

public class CashPayment extends Payment{
    public CashPayment(Double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán tiền mặt!");
    }
}
