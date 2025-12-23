package BT02;

import java.util.Scanner;

public abstract class Pet {
    public static final String petIDRegex = "^[CD].{3}$";
    private String petId;
    private String petName;
    private int  petAge;
    public Pet(){}

    public Pet(String petId, String petName, int petAge) {
        this.petId = petId;
        this.petName = petName;
        this.petAge = petAge;
    }

    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getPetAge() {
        return petAge;
    }

    public void setPetAge(int petAge) {
        this.petAge = petAge;
    }

    public void inputData(Scanner scanner){
        System.out.println("Nhập vào Pet ID: ");
        boolean isValid;
        do {
            this.petId = scanner.next();
            if (petId.matches(petIDRegex)) {
                isValid = true;
            } else {
                System.out.println("Vui lòng nhập lại Pet ID");
                isValid = false;
            }
        } while (!isValid);

        System.out.println("Nhập vào Tên Pet: ");
        do {
            this.petName = scanner.next();
            if (petName.length() >= 5 && petName.length() <= 50) {
                isValid = true;
            } else {
                System.out.println("Nhập lại Pet Name (5 - 50 ký tự)");
                isValid = false;
            }
        } while (!isValid);

        System.out.println("Nhập vào tuổi pet: ");
        do {
            try {
                scanner.nextLine();
                this.petAge = Integer.parseInt(scanner.nextLine());
                if (petAge > 0) {
                    isValid = true;
                } else {
                    System.out.println("Tuổi pet phải lớn hơn 0");
                    isValid = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("Tuổi pet phải là số");
                isValid = false;
            }
        } while (!isValid);
    }

    public void displayData(){
        System.out.println("______________________");
        System.out.println("ID: "+petId);
        System.out.println("Name: "+petName);
        System.out.println("Age: "+petAge);
    }

    public  void speak(){
    }
}
