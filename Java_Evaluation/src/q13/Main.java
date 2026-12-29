package q13;

import java.util.LinkedList;

public class Main {
	public static void main(String[] args) {
		EmpPojo empPojo1 = new EmpPojo();
		empPojo1.setId(1);
		empPojo1.setName("Tom");
		empPojo1.setSal(20000);
		
		EmpPojo empPojo2 = new EmpPojo();
		empPojo2.setId(2);
		empPojo2.setName("Harry");
		empPojo2.setSal(30000);
		
		EmpPojo empPojo3 = new EmpPojo();
		empPojo3.setId(3);
		empPojo3.setName("Jerry");
		empPojo3.setSal(40000);
		
		EmpPojo empPojo4 = new EmpPojo();
		empPojo4.setId(4);
		empPojo4.setName("Peter");
		empPojo4.setSal(50000);
		
		EmpPojo empPojo5 = new EmpPojo();
		empPojo5.setId(5);
		empPojo5.setName("Keith");
		empPojo5.setSal(60000);
		
		LinkedList<EmpPojo> linkedlist = new LinkedList<EmpPojo>();
		linkedlist.add(empPojo1);
		linkedlist.add(empPojo2);
		linkedlist.add(empPojo3);
		linkedlist.add(empPojo4);
		linkedlist.add(empPojo5);
		
		Operations operations = new Operations_Implementor();
		operations.insertData(linkedlist);
		operations.showData();
		System.out.println("-------------------------------------------");
		operations.updateData(3, "mickey");
		operations.showData();
		System.out.println("-------------------------------------------");
		operations.deleteData(5);
		operations.showData();
		System.out.println("-------------------------------------------");
		operations.searchData(4);
		
		
	
	}
}
