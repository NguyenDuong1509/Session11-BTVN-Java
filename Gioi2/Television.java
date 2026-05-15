package Ss11Rikke;

import java.sql.SQLOutput;

public class Television extends Device implements Connectable{
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        System.out.println(getName()+ ": Television đang mở");
    }

    @Override
    public void turnOff() {
        System.out.println(getName()+": Television đang tắt");
    }

    @Override
    public void connectWifi() {
        System.out.println(getName()+": Television đang kết nối wifi");
    }

    public static void main(String[] args) {
        Device[] devices = new Device[3];
        devices[0] = new SmartPhone(1,"Samsung");
        devices[1] = new Laptop(2,"Asus");
        devices[2] = new Television(3,"Sony");

        for(Device d : devices){
            d.turnOn();
            d.turnOff();
            if(d instanceof Connectable) {
                ((Connectable)d).connectWifi();
            }
            if(d instanceof Chargeable) {
                ((Chargeable)d).charge();
            }

        }

    }
}
