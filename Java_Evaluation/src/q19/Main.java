package q19;
class Hospital{
	static String h_name = "Apex";
	String disease_name = "Malaria";
	void patientDetails() {
		String p_name = "Tom";
		System.out.println(p_name+" is diagnosed with "+disease_name);
	}
}
public class Main {
	public static void main(String[] args) {
		Hospital h = new Hospital();
		System.out.println(Hospital.h_name);
		h.patientDetails();
	}
}
