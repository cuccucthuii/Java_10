package HomeWork.G02;

public class Car {
    public int currentSpeed = 0;

    public void accelerate(){
        currentSpeed += 10;
        System.out.println("Car accelerate default = 10Km/h");
    }

    public void accelerate(int speed){
        currentSpeed += speed;
        System.out.printf("Car accelerate by speed = %d km/h\n", speed);
    }

    public void accelerate(int speed, int seconds){
        int increate = seconds * speed;
        currentSpeed += increate;
        System.out.println("Car accelerate by speed = " + increate + " km/h (speed * time)");
    }

    public void printSpeed(){
        System.out.println("Current speed: "+ currentSpeed +" km/h");
    }
}
