package Ss11Rikke;

public class SmartPhone extends Device implements Connectable,Chargeable{
    public SmartPhone(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(getName()+": SmartPhone đang bật");
    }

    @Override
    public void turnOff() {
        System.out.println(getName()+": SmartPhone đang tắt");
    }

    @Override
    public void charge() {
        System.out.println(getName()+": SmartPhone đang sạc pin");
    }

    @Override
    public void connectWifi() {
        System.out.println(getName()+": SmartPhone đang kết nối Wifi");
    }
}
