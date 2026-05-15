package Ss11Rikke;

public class Circle extends Shape implements Drawable {
    private Double radius;

    public Circle(String name, Double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void draw() {
        System.out.println("Đã vẽ hình tròn:" + name);
    }

    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
         shapes[0] = new Rectangle("Hình chữ nhật",15d,27d);
         shapes[1] = new Rectangle("Hình chữ nhật",10d,20d);
         shapes[2] = new Circle("Hình tròn",15d);

         for(Shape s : shapes) {
             s.displayInfo();
             System.out.println("Diện tích:" + String.format("%.2f\n",s.getArea()));
             System.out.println("Chu vi:" +String.format("%.2f",s.getPerimeter()));
             if(s instanceof Drawable) {
                 ((Drawable) s).draw();
             }
         }
    }
}
