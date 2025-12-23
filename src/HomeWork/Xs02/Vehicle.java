package HomeWork.Xs02;

import java.util.Scanner;

public class Vehicle {
    private String brand;
    private int year;

    public Vehicle() {
    }

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void inputData(Scanner scanner) {
        System.out.println("Nhap vao branch: ");
        this.brand = scanner.nextLine();
        System.out.println("Nhap vao year: ");
        this.year = Integer.parseInt(scanner.nextLine());
    }

    public void showInfo(){
        System.out.println("______________________");
        System.out.println("Brand: " + getBrand());
        System.out.println("Year: " + getYear());
    }

    public void startEngine(){
        System.out.println("Overiding: startEngine");
    }

    public void move(){
        System.out.println("Vehicle is moving.");
    }

    public void move (int speed){
        System.out.printf("Vehicle is moving %d speed\n", speed);
    }

}
