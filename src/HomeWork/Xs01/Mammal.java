package HomeWork.Xs01;

import java.util.Scanner;

public class Mammal extends Animal{
    private boolean hasFur;

    public Mammal() {
    }

    public Mammal(String name, int age, boolean hasFur) {
        super(name, age);
        this.hasFur = hasFur;
    }

    public boolean isHasFur() {
        return hasFur;
    }

    public void setHasFur(boolean hasFur) {
        this.hasFur = hasFur;
    }

    public void showInfo(){
        super.showInfo();
        System.out.println("HasFur: " + hasFur);
    }

    public void createAnimal(Scanner scanner){
        super.createAnimal(scanner);
        System.out.println("HasFur: ");
        this.hasFur = Boolean.parseBoolean(scanner.nextLine());
    }
}
