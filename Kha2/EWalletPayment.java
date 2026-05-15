package Ss11Rikke;

public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(Double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Thanh toán bằng ví điện tử!");
    }

    @Override
    public void refund() {
        System.out.println("Hoàn tiền về ví điện tử");
    }

    public static void main(String[] args) {
        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment(200.d);
        payments[1] = new CreditCardPayment(400.d);
        payments[2] = new EWalletPayment(500.d);

        for(Payment p : payments) {
            p.pay();
            p.printAmount();
            if(p instanceof Refundable) {
                ((Refundable) p).refund();
            } else {
                System.out.println("Không hỗ trợ hoàn tiền");
            }
        }
    }
}
