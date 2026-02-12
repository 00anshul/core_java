package collections;

import java.util.HashMap;
import java.util.Map;

public class map1 {
public static void main(String[] args) {
	Map <Integer , String> m = new HashMap<>();
	m.put(101, "Ram");
	m.put(102, "Bob");
	m.put(103, "Joe");
	m.put(104, "Tom");
	m.put(105, "Roy");
	m.put(105, "Roy");
	System.out.println(m);
	
	System.out.println(m.keySet());
	
	System.out.println(m.values());
	
	System.out.println(m.entrySet());
	
	m.replace(105, "Coll");
	
	System.out.println(m);
	
	
}
}
