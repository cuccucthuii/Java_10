package HomeWork.K01;

public class Dog extends Animal{

    public Dog() {
    }

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound(){

        System.out.println(""+this.getName()+" :Gau Gau");
    }
}
