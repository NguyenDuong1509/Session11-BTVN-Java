package Ss11Rikke;

public class Laptop extends Device implements Connectable,Chargeable{
    public Laptop(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(getName()+": Laptop đang mở");
    }

    @Override
    public void turnOff() {
        System.out.println(getName()+": Laptop đang tắt");
    }

    @Override
    public void charge() {
        System.out.println(getName()+": Laptop đang sạc pin");
    }

    @Override
    public void connectWifi() {
        System.out.println(getName()+": Laptop đang kết nối wifi");
    }
}
