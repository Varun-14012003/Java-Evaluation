package q15;

import java.util.Iterator;
import java.util.Properties;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		Properties properties = new Properties();
		properties.put("India", "Delhi");
		properties.put("USA", "WDC");
		properties.put("Japan", "Tokyo");
		properties.put("Pakistan", "Islamabad");
		
		Set set = properties.keySet();
		
		Iterator iterator = set.iterator();
		while (iterator.hasNext()) {
			String key = (String) iterator.next();
			System.out.println(key +"      "+properties.getProperty(key));
		}
		String string = properties.getProperty("Australia", "not found");
		System.out.println(string);
	}
}
