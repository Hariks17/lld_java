package DesignPattern.Creational;

interface Pizza{
    void bake();
}

class Morgarita implements Pizza{

    @Override
    public void bake() {
        System.out.println("Baking Morgarita");
    }
}

class VegSupreme implements Pizza{

    @Override
    public void bake() {
        System.out.println("Baking VegSupreme ");
    }
}

class PizzaFactory{
    Pizza getPizza(String type){
        if(type.equalsIgnoreCase("Morgarita")){
            return new Morgarita();
        }
        else if(type.equalsIgnoreCase("VegSupreme"))
        {
            return new VegSupreme();
        }

        return null;
    }
}


public class FactoryPattern {
    public static void main(String[] args) {
        PizzaFactory pizzaFactory = new PizzaFactory();

        Pizza margarita = pizzaFactory.getPizza("VegSupreme");
        margarita.bake();
    }

}



