package HomeWork.K02;

public class Rectangle extends Shape {
    private double height;
    private double width;

    public Rectangle() {
    }

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getLength() {
        return height;
    }

    public void setLength(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public void area(){
       double area = height * width;
        System.out.printf("Area of rectangle: %.1f" , area);
    }
}
