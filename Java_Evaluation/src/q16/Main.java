package q16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Product implements Comparable<Product> {
    String name;
    int id;
    double price;

    public Product(String name, int id, double price) {
        super();
        this.name = name;
        this.id = id;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product [name=" + name + ", id=" + id + ", price=" + price + "]";
    }

    @Override
    public int compareTo(Product o) {
        return Integer.compare(this.id, o.id);
    }
}

public class Main {

    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 3, 55000);
        Product p2 = new Product("Mouse", 2, 500);
        Product p3 = new Product("Phone", 5, 20000);
        Product p4 = new Product("Keyboard", 4, 1500);

        List<Product> products = new ArrayList<Product>();
        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);

        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            System.out.println(product);
        }

        Collections.sort(products);
        System.out.println("-----------------------------------------------");
        Iterator<Product> iterator2 = products.iterator();
        while (iterator2.hasNext()) {
            Product product = iterator2.next();
            System.out.println(product);
        }
    }
}
