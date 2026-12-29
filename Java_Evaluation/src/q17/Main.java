package q17;

class Hospital{
	static String h_name = "Apex";
	static String address = "Borivali";
	int id = 10;
	double bill = 2000;
	
	static void displayInfo() {
		System.out.println("Hospital name: "+h_name);
		System.out.println("Hospital Address: "+address);
	}
	
	void displayDetails() {
		System.out.println("Patient ID: "+id);
		System.out.println("Bill: "+bill);
	}
}
public class Main {
	public static void main(String[] args) {
		Hospital h = new Hospital();
		h.displayDetails();
		Hospital.displayInfo();
	}
}
