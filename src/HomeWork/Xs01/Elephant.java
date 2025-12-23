package HomeWork.Xs01;

public class Elephant extends Mammal{

    protected String food = "Rau";

    @Override
    public void makeSound() {
        System.out.println("Dumbo says: Pawoooo!");
    }

    public void sprayWater(){
        System.out.println("Dumbo spraying the water");
    }

    @Override
    public void eat(){
        System.out.println("Elephant eating qua");
        eat(food);
    }

    @Override
    public void eat(String food){
        System.out.printf("Elephant eating (String) %s",food);
        System.out.println();
    }
}
