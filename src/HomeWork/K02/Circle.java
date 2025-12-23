package HomeWork.K02;

public class Circle extends Shape{
    private double radius;
    public Circle(){}

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public void area(){
        double area = Math.PI * radius * radius;
        System.out.printf("Area of circle: %.2f " , area);
    }
}
