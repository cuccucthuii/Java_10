package HomeWork.Xs02;

import HomeWork.Xs01.Cat;

import java.util.Scanner;

public class VehicleApp {
    public static Vehicle[] arrVehicle = new Vehicle[100];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleApp va = new VehicleApp();
        do {
            System.out.println("============ VEHICLE MANAGEMENT MENU ============");
            System.out.println("1. Hiển thị thông tin tất cả phương tiện");
            System.out.println("2. Kiểm tra Overriding: startEngine()");
            System.out.println("3. Kiểm tra Overloading: move()");
            System.out.println("4. Kiểm tra đa hình runtime (mảng Vehicle[])");
            System.out.println("5. Gọi các hành vi đặc trưng theo loại");
            System.out.println("6. Thêm phương tiện mới (Car/Motorcycle/Truck)");
            System.out.println("0. Thoát");
            System.out.println("=================================================");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 0:
                    System.exit(0);
                    break;
                case 1:
                    va.displayAllVehicles();
                    break;
                case 2:
                    System.out.println("START ENGINE");
                    va.showStartEngine();
                    break;
                case 3:
                    System.out.println("OVERLOADING");
                    va.move();
                    break;
                case 4:
                    System.out.println("OVERRIDING RUNTIME");
                    va.showRunTime();
                    break;
                case 5:
                    System.out.println("Hành vi đặc trưng của từng loại!");
                    va.showCharacteristicBehavior();
                    break;
                case 6:
                    va.createVehicle(scanner);
                    break;
                default:
            }
        } while (true);
    }

    public void displayAllVehicles(){
        if (currentIndex == 0){
            System.err.println("Chua co data!");
            return;
        }
        System.out.println("Danh sách xe");
        for (int i = 0; i < currentIndex ; i++) {
            arrVehicle[i].showInfo();
        }
    }

    public void showStartEngine(){
        Truck truck = new Truck();
        truck.startEngine();

        Motorcycle motorcycle = new Motorcycle();
        motorcycle.startEngine();

        Car car = new Car();
        car.startEngine();
    }

    public void showRunTime(){
        if (currentIndex == 0){
            System.err.println("Chua co data!");
            return;
        }

        for (int i = 0; i < currentIndex; i++) {
            arrVehicle[i].startEngine();
        }
    }

    public void createVehicle(Scanner scanner){
        System.out.println("Loai (car/motorcycle/truck): ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("car")){
                arrVehicle[currentIndex] = new Car();
                arrVehicle[currentIndex].inputData(scanner);
                currentIndex++;
            }else if  (name.equalsIgnoreCase("truck")){
                arrVehicle[currentIndex] = new Truck();
                arrVehicle[currentIndex].inputData(scanner);
                currentIndex++;
            }else if (name.equalsIgnoreCase("motorcycle")){
                arrVehicle[currentIndex] = new Motorcycle();
                arrVehicle[currentIndex].inputData(scanner);
                currentIndex++;
            }else{
                System.err.println("Nhap sai. Vui long nhap lai");
            }
    }

    public void move(){
        if (currentIndex == 0){
            System.out.println("Chua co data");
            return;
        }

        for (int i = 0; i < currentIndex; i++) {
            if (arrVehicle[i] instanceof Car){
                arrVehicle[i].move();
                arrVehicle[i].move(20);
            }else if (arrVehicle[i] instanceof Truck){
                arrVehicle[i].move();
                arrVehicle[i].move(50);
            }else if (arrVehicle[i] instanceof Motorcycle){
                arrVehicle[i].move();
                arrVehicle[i].move(70);
            }
        }
    }

    public void showCharacteristicBehavior(){
        Truck truck = new Truck();
        truck.loadCargo();
        Motorcycle motorcycle = new Motorcycle();
        motorcycle.doWheelie();
        Car car = new Car();
        car.openTrunk();
    }
}
