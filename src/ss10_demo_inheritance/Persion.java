package ss10_demo_inheritance;

import java.util.Scanner;

public class Persion {
    private String fullName;
    private int age;
    private String address;
    private boolean sex;

    public Persion() {
    }

    public Persion(String fullName, int age, String address, boolean sex) {
        this.fullName = fullName;
        this.age = age;
        this.address = address;
        this.sex = sex;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    public void inputPersion(Scanner scanner) {
        System.out.println("Nhap thong tin");
    }

    public void displayPersion(){
        System.out.println("Hien thi thong tin");
    }


}
