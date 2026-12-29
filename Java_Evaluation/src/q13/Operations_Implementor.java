package q13;

import java.util.LinkedList;
import java.util.ListIterator;

public class Operations_Implementor implements Operations{
	LinkedList<EmpPojo> db = new LinkedList<EmpPojo>();
	@Override
	public void insert(LinkedList<EmpPojo> linkedList) {
		// TODO Auto-generated method stub
		db.addAll(linkedList);
		System.out.println("Data Inserted...");
	}

	@Override
	public void update(int id, String name) {
		// TODO Auto-generated method stub
		ListIterator<EmpPojo> listIterator = db.listIterator();
		while (listIterator.hasNext()) {
			EmpPojo empPojo = (EmpPojo) listIterator.next();
			if(id == empPojo.getId()) {
				empPojo.setName(name);
				System.out.println("Data Updated");
			}
		}
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		ListIterator<EmpPojo> listIterator = db.listIterator();
		while (listIterator.hasNext()) {
			EmpPojo empPojo = (EmpPojo) listIterator.next();
			if(id == empPojo.getId()) {
				db.remove(empPojo);
				System.out.println("Data deleted");
			}
		}
	}

	@Override
	public void Show() {
		// TODO Auto-generated method stub
		ListIterator<EmpPojo> listIterator = db.listIterator();
		while (listIterator.hasNext()) {
			EmpPojo empPojo = (EmpPojo) listIterator.next();
			System.out.println(empPojo);
		}
	}

	@Override
	public void searchElements(int id) {
		// TODO Auto-generated method stub
		ListIterator<EmpPojo> listIterator = db.listIterator();
		while (listIterator.hasNext()) {
			EmpPojo empPojo = (EmpPojo) listIterator.next();
			if(id == empPojo.getId()) {
				System.out.println(empPojo);
				System.out.println("Found");
			}
			
		}
	}
	
}
