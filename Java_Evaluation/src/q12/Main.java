package q12;
class Product{
	static String p_name = "Chocolate";
	static String b_name = "KitKat";
	int id = 10;
	double mrp = 20;
	
	static void displayInfo() {
		System.out.println("Product name: "+p_name);
		System.out.println("Brand Name: "+b_name);
	}
	
	void displayDetails() {
		System.out.println("Product ID: "+id);
		System.out.println("Product price: "+mrp);
	}
}
public class Main {
	public static void main(String[] args) {
		Product p = new Product();
		p.displayDetails();
		Product.displayInfo();
	}
}
