package q13;

import java.util.LinkedList;

public interface Operations {
	void insert(LinkedList<EmpPojo> linkedList);
	void update(int id, String name);
	void delete(int id);
	void Show();
	void searchElements(int id);
}
