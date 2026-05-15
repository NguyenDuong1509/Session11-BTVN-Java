package Ss11Rikke;

public class Rectangle extends Shape implements Drawable {
    private Double width;
    private Double height;

    public Rectangle(String name,Double width, Double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    double getArea() {
        return width * height;
    }

    @Override
    double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("Đã vẽ hình chữ nhật: " + name);
    }
}
