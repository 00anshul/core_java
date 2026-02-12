package collections;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class example2 {
public static void main(String[] args) {
	ArrayList <Integer> a= new ArrayList<>();
	a.add(10);
	a.add(20);
	a.add(30);
	System.out.println(a);
	
	a.addFirst(0);
	System.out.println(a);
	
	a.addLast(40);
	System.out.println(a);
	
	for(Integer q : a) {
		System.out.println(q);
	}
	
	ArrayList<String> s = new ArrayList<>();
	s.add("red");
	s.add("blue");
	s.add("green");
	s.add("yellow");
	s.add("pink");
	System.out.println(s);
	
	for(String w : s) {
		System.out.println(w);
	}
	
	
}
}
