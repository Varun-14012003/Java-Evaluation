package q6;

class Patient{
	private int id;
	private String name;
	private String disease_name;
	private double bill_amt;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDisease_name() {
		return disease_name;
	}
	public void setDisease_name(String disease_name) {
		this.disease_name = disease_name;
	}
	public double getBill_amt() {
		return bill_amt;
	}
	public void setBill_amt(double bill_amt) {
		this.bill_amt = bill_amt;
	}
	@Override
	public String toString() {
		return "Patient [id=" + id + ", name=" + name + ", disease_name=" + disease_name + ", bill_amt=" + bill_amt
				+ "]";
	}
}

public class Main {
	public static void main(String[] args) {
		Patient p = new Patient();
		p.setId(1);
		p.setName("Tom");
		p.setDisease_name("Fever");
		p.setBill_amt(500);
		
		System.out.println(p.getId());
		System.out.println(p.getName());
		System.out.println(p.getDisease_name());
		System.out.println(p.getBill_amt());
	}
}
