package Ss11Rikke;

interface Drawable {
    void draw();
}
public abstract class Shape {
    protected String name;

    public Shape() {
    }

    public Shape(String name) {
        this.name = name;
    }

    abstract double getArea();
    abstract double getPerimeter();

    public void displayInfo(){
        System.out.println("Tên hình:"+name);
    }
}
