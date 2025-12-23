package ss10_demo_polymorphism;

public class OverloadingDemo {
    public int add(int a, int b) {
        return a + b;
    }

    public float add(float a, float b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public void hello(int number, String name) {

    }

    public void hello(String name, int number) {

    }
}
