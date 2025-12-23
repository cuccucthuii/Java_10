package HomeWork.G01;

public class Computer {
    public double calculatePrice(double basePrice){
        System.out.println("Price = Base: " + basePrice);
        return basePrice;
    }

    public double caculatePrice(double basePrice, double tax){
        double total =  basePrice + tax;
        System.out.println("Price ( Base Price + Tax ): " + total);
        return total;
    }

    public double caculatePrice(double basePrice, double tax, double discount){
        double total =  (basePrice + tax) - discount;
        System.out.println("Price ( Base Price + Tax ) - discount: " + total);
        return total;
    }

}
