package q16;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Emp implements Comparable<Emp>{
	String name;
	int id;
	double sal;
	
	public Emp(String name, int id, double sal) {
		super();
		this.name = name;
		this.id = id;
		this.sal = sal;
	}

	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", sal=" + sal + "]";
	}

	@Override
	public int compareTo(Emp o) {
		// TODO Auto-generated method stub
		if (this.id < o.id) {
			return -1;
		} else if (this.id > o.id) {
			return 1;
		} else {
			return 0;
		}
	}
	
	
}
public class Main {

	public static void main(String[] args) {
		Emp emp1 = new Emp("Tom", 3, 20000);
		Emp emp2 = new Emp("Harry", 2, 50000);
		Emp emp3 = new Emp("Peter", 5, 30000);
		Emp emp4 = new Emp("Jerry", 4, 10000);
		
		List<Emp> emps = new ArrayList<Emp>();
		emps.add(emp1);
		emps.add(emp2);
		emps.add(emp3);
		emps.add(emp4);
		
		Iterator<Emp> iterator = emps.iterator();
		while (iterator.hasNext()) {
			Emp emp = (Emp) iterator.next();
			System.out.println(emp);
		}
		
		Collections.sort(emps);
		System.out.println("-----------------------------------------------");
		Iterator<Emp> iterator2 = emps.iterator();
		while (iterator2.hasNext()) {
			Emp emp = (Emp) iterator2.next();
			System.out.println(emp);
		}
		Collections.sort(emps,new SalComparator());
		System.out.println("-----------------------------------------------");
		Iterator<Emp> iterator3 = emps.iterator();
		while (iterator3.hasNext()) {
			Emp emp = (Emp) iterator3.next();
			System.out.println(emp);
		}
	}
}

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
