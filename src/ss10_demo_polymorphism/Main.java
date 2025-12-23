package ss10_demo_polymorphism;

public class Main {
    public static void main(String[] args) {
        OverloadingDemo overloadingDemo = new OverloadingDemo();
        ChildClass childClass = new ChildClass();
        childClass.sayHello();

        //Downcasting - Tuong minh
        Animal animal = new Animal();
//        Dog dog = (Dog) animal;
//        dog.sound();

        //Upcasting - Ngam dinh
        Dog dog2 = new Dog();
        Animal animal2 = dog2;
        animal2.sound();
    }
}
