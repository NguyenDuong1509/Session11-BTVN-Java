package Ss11Rikke;


interface Refundable {
    void refund();
}
public abstract class Payment {
    protected Double amount;

    public Payment(Double amount) {
        this.amount = amount;
    }

    public abstract void pay();
    public void printAmount() {

        System.out.println("Số lượng:" + amount);
    }


}
