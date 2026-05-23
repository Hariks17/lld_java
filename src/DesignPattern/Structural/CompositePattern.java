package DesignPattern.Structural;


import java.util.ArrayList;
import java.util.List;

interface CartItem{
    double getPrice();
    void display(String item);
}

class Product implements CartItem{

    private String item;
    private double price;


    Product(String item,double price){
        this.item = item;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String item) {
        System.out.println("Item "+item+" with price "+price);
    }
}

class ProductBundle implements CartItem{
    private String bundleName;
    private List<CartItem> items = new ArrayList<>();

    ProductBundle(String bundleName){
        this.bundleName = bundleName;
    }

    void addItems(CartItem item){
        items.add(item);
    }


    @Override
    public double getPrice() {
        return items.stream()
                .mapToDouble(e -> e.getPrice())
                .sum();
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Bundle: " + bundleName);
        for (CartItem item : items) {
            item.display(indent + "  ");
        }
    }
}
public class CompositePattern {
    public static void main(String[] args) {
        Product p1 = new Product("Pen",20);
        Product p2 = new Product("Pencil",20);

        ProductBundle productBundle = new ProductBundle("Book");

        productBundle.addItems(new Product("Physics",100));
        productBundle.addItems(new Product("Maths",200));


        List<CartItem> cart = new ArrayList<>();

        cart.add(p1);
        cart.add(p2);
        cart.add(productBundle);

        for(CartItem item:cart){
            item.display("Products");
        }

    }
}
