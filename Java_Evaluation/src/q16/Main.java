package q16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Product implements Comparable<Product> {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    @Override
    public String toString() {
        return id + " " + name + " " + price;
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(101, "Laptop", 55000));
        products.add(new Product(102, "Mouse", 500));
        products.add(new Product(103, "Phone", 20000));

        Collections.sort(products);

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
