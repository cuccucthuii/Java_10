package HomeWork.Xs02;

public class Motorcycle extends MotorVehicle{
    public int speed = 200;
    public void startEngine(){
        super.startEngine();
        System.out.println("Honda (Motorcycle) engine start: Brum Brum!");
    }

    public void doWheelie(){
        System.out.println("Do Wheelie");
    }

    @Override
    public void move()
    {
        System.out.println("Motorcycle is moving");
        move(speed);
    }

    @Override
    public void move(int speed){
        System.out.printf("Motorcycle is moving Speed: %d\n", speed);
    }
}
