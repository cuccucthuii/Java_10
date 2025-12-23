package HomeWork.Xs02;

public class Truck extends MotorVehicle{

    public int speed = 170;

    public void startEngine(){
        super.startEngine();
        System.out.println("Volvo (Truck) engine start: RRRRRR!");
    }

    public void loadCargo(){
        System.out.println("Load Cargo");
    }

    @Override
    public void move(){
        System.out.println("Volvo (Truck) is moving");
        move(speed);
    }

    @Override
    public void move(int speed){
        System.out.printf("Volvo (Truck) is moving speed: %d\n", speed);
    }
}
