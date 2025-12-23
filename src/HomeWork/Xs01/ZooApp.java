package HomeWork.Xs01;

import java.util.Scanner;

public class ZooApp {
    public static Animal[] animals = new Animal[100];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        ZooApp za = new ZooApp();
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("==================== ZOO MANAGEMENT MENU ====================");
            System.out.println("1. Tạo đối tượng và hiển thị thông tin (Kế thừa + super)");
            System.out.println("2. Kiểm tra Overriding: gọi makeSound() của từng con vật");
            System.out.println("3. Kiểm tra Overloading: gọi eat() và eat(String)");
            System.out.println("4. Kiểm tra đa hình runtime (Animal array)");
            System.out.println("5. Gọi phương thức đặc trưng của từng loài");
            System.out.println("0. Thoát chương trình");
            System.out.println("==============================================================");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 0:
                    System.exit(0);
                    break;
                case 1:
                    System.out.println("--- NHẬP THÔNG TIN ĐỘNG VẬT ---");
                    za.createAnimal(scanner);
                    break;
                case 2:
                    System.out.println("--- OVERRIDING: MAKESOUND() ---");
                    za.checkOverriding();
                    break;
                case 3:
                    System.out.println("--- OVERLOADING: EAT() ---");
                    za.eat();
                    break;
                case 4:
                    System.out.println("--- POLYMORPHISM RUNTIME ---");
                    za.runTime();
                    break;
                case 5:
                    System.out.println("--- PHƯƠNG THỨC RIÊNG CỦA TỪNG LOÀI ---");
                    za.callCharacteristicMethod();
                    break;
                default:
                    System.out.println("Vui long nhap tu 0 - 5");
            }
        } while (true);
    }

    public void createAnimal(Scanner scanner){
        System.out.println("Loài(Dog/Cat/Elephant): ");
        String choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("Dog")) {
            animals[currentIndex] = new Dog();
            animals[currentIndex].createAnimal(scanner);
            currentIndex++;
        }else if (choice.equalsIgnoreCase("Cat")) {
            animals[currentIndex] = new Cat();
            animals[currentIndex].createAnimal(scanner);
            currentIndex++;
        }else if (choice.equalsIgnoreCase("Elephant")) {
            animals[currentIndex] = new Elephant();
            animals[currentIndex].createAnimal(scanner);
            currentIndex++;
        }else{
            System.err.println("Vui lòng chọn đúng loài!");
        }

        System.out.println("--- THÔNG TIN CÁC LOÀI ĐỘNG VẬT ---");
        for (int i = 0; i < currentIndex; i++) {
            animals[i].showInfo();
        }
    }

    public void checkOverriding(){
        Cat cat = new Cat();
        cat.makeSound();

        Dog dog = new Dog();
        dog.makeSound();

        Elephant elephant = new Elephant();
        elephant.makeSound();
    }

    public void eat(){
        Cat cat = new Cat();
        cat.eat();
        Dog dog = new Dog();
        dog.eat();
        Elephant elephant = new Elephant();
        elephant.eat();
    }

    public void runTime(){
        if (currentIndex == 0){
            System.out.println("Chua co du lieu");
            return;
        }
        for (int i = 0; i < currentIndex; i++) {
            animals[i].makeSound();
        }

    }

    public void callCharacteristicMethod(){
        Cat cat = new Cat();
        cat.climbTree();
        Dog dog = new Dog();
        dog.fetchBall();
        Elephant elephant = new Elephant();
        elephant.sprayWater();
    }
}
