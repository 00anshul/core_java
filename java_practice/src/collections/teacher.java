package collections;

import java.util.HashSet;
import java.util.Set;

public class teacher {
public static void main(String[] args) {
	Set<String> s = new HashSet<>();
	s.add("Ram");
	s.add("Bob");
	System.out.println(s);
	System.out.println(s.hashCode());
	System.out.println(s.contains("Ram"));
	
}
}
