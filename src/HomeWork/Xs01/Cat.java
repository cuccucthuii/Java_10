package HomeWork.Xs01;

public class Cat extends Mammal{

    private String food = "Bate";

    @Override
    public void makeSound() {
        System.out.println("Mimi says: Meow Meow!");
    }

    public void climbTree(){
        System.out.println("Mimi climbing the tree");
    }

    @Override
    public void eat(){
        System.out.println("Mew eating fish");
        eat(food);
    }

    @Override
    public void eat(String food){
        System.out.printf("Meo eating (String) %s",food);
        System.out.println();
    }


}
