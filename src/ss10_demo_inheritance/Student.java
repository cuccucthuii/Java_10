package ss10_demo_inheritance;

import java.util.Scanner;

public class Student extends Persion{
    // Thừa hưởng các thuộc tính, constructor, phuong thuc của lớp cha
    // Thuoc tinh rieng
    private String studentId;
    private float avgMark;
    // Constructor rieng
    public Student(){}

    public Student(String fullName, int age, String address, boolean sex, String studentId, float avgMark) {
        super(fullName, age, address, sex);
        this.studentId = studentId;
        this.avgMark = avgMark;
    }

    // phuong thuc rieng

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public float getAvgMark() {
        return avgMark;
    }

    public void setAvgMark(float avgMark) {
        this.avgMark = avgMark;
    }

    public void inputStudent(Scanner scanner){
        System.out.println("Nhap vao thong tin sv");
        super.inputPersion(scanner);
        System.out.println("ID Student: ");
        this.studentId = scanner.next();
        System.out.println("AvgMark: ");
        this.avgMark = Float.parseFloat(scanner.next());
    }

    public void displayStudent(){
        super.displayPersion();
        System.out.println("ID Student: "+studentId+" -- AVG Mark: "+avgMark);
    }
}
