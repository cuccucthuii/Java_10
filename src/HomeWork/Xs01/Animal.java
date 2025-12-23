package HomeWork.Xs01;

import java.util.Scanner;

public class Animal {
    private String name;
    private int age;

    public Animal(){
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void showInfo(){
        System.out.println("-------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void createAnimal(Scanner scanner){
        System.out.println("Name: ");
        this.name = scanner.nextLine();
        System.out.println("Age: ");
        this.age = Integer.parseInt(scanner.nextLine());
    }



    public void makeSound(){
        System.out.println("Making Sound");
    }

    public void eat(){
    }

    public void eat(String food){
    }
}
