package OOPS.SOLID.O;

interface DiscountCalculator{
    double getPrice(double price);
}

class Flat10 implements DiscountCalculator{

    @Override
    public double getPrice(double price) {
        return price-10;
    }
}
class Percent20 implements  DiscountCalculator{

    @Override
    public double getPrice(double price) {
        return price*0.80;
    }
}

public class DiscountService {

    public static void main(String[] args) {
        DiscountCalculator discountCalculator = new Flat10();

        System.out.println("Price: "+discountCalculator.getPrice(100));
    }
}
