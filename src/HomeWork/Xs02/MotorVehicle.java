package HomeWork.Xs02;

import java.util.Scanner;

public class MotorVehicle extends Vehicle{
    private FuelType fuelType;

    public MotorVehicle() {
    }

    public MotorVehicle(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public MotorVehicle(String brand, int year, FuelType fuelType) {
        super(brand, year);
        this.fuelType = fuelType;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Fuel Type: " + fuelType);
    }

    @Override
    public void inputData(Scanner scanner) {
        super.inputData(scanner);
        System.out.print("Fuel Type: ");
        this.fuelType = FuelType.valueOf(scanner.nextLine());
    }

    @Override
    public void move(){
        System.out.println("Vehicle is moving.");
    }
    @Override
    public void move (int speed){
        System.out.printf("Vehicle is moving %d speed\n", speed);
    }
}
