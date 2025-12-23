package HomeWork.G02;

public class Main {
    public static void main(String[] args) {
        Car car = new Car();
        car.accelerate();
        car.printSpeed();

        car.accelerate(20);
        car.printSpeed();

        car.accelerate(20,1);
        car.printSpeed();

    }
}
