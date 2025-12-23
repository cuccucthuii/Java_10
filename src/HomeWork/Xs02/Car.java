package HomeWork.Xs02;

public class Car extends MotorVehicle{
    public int speed = 299;

    public void startEngine(){
        super.startEngine();
        System.out.println("Toyota (Car) engine start: Vroom Vroom!");
    }

    public void openTrunk(){
        System.out.println("Open Trunk");
    }

    @Override
    public void move(){
        System.out.println("Toyota (Car) is moving");
        move(speed);
    }

    @Override
    public void move(int speed){
        System.out.printf("Toyota (Car) is moving speed: %d\n", speed);
    }
}
