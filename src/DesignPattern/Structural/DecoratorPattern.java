package DesignPattern.Structural;

interface Pizza{
    String getDescription();
    double getCost();
}


class PlainPizza implements Pizza{

    @Override
    public String getDescription() {
        return "Plain Pizza ,";
    }

    @Override
    public double getCost() {
        return 200;
    }
}

// Decorator Class
abstract class PizzaDecorator implements Pizza{
    protected Pizza pizza;
    PizzaDecorator(Pizza pizza){
        this.pizza = pizza;
    }
}


// Concrete Class

class CheesePizza extends PizzaDecorator{
    CheesePizza(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription()+"More Pizza";
    }

    @Override
    public double getCost() {
        return pizza.getCost()+40;
    }
}

class MargheritaPizza extends PizzaDecorator{
    MargheritaPizza(Pizza pizza){
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription()+"with Margherita";
    }

    @Override
    public double getCost() {
        return pizza.getCost()+100;
    }
}

public class DecoratorPattern {
    public static void main(String[] args) {
        Pizza pizza = new CheesePizza(new PlainPizza());
        Pizza pizza1 = new MargheritaPizza(new PlainPizza());

        System.out.println("Cheese Pizza cost "+ pizza.getCost());
        System.out.println("Margharita Pizza cost "+ pizza1.getCost());

    }
}
