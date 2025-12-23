package BT02;

import ss10_demo_polymorphism.Animal;

public class Cat extends Pet {
    public Cat() {
    }

    public Cat(String petId, String petName, int petAge) {
        super(petId, petName, petAge);
    }

    @Override
    public  void speak(){
        System.out.println("Meow Meow");
    }
}
