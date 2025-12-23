package HomeWork.Xs01;

public class Dog extends Mammal{
    protected String food = "Xuong";
    @Override
    public void makeSound() {
        System.out.println("Buddy says: Woof Woof!");
    }

    public void fetchBall(){
        System.out.println("Buddy is fetching the ball");
    }

    @Override
    public void eat(){
        System.out.println("Dog eating rice");
        eat(food);
    }

    @Override
    public void eat(String food){
        System.out.printf("Dog eating (String) %s",food);
        System.out.println();
    }
}
