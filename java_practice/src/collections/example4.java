package collections;

import java.util.ArrayList;


public class example4 {
	
public static void main(String[] args) {
	ArrayList <studemt> s= new ArrayList <>();
	s.add(new studemt (101,"ram"));
	s.add(new studemt (102,"vram"));
	
	
	ArrayList  a= new ArrayList <>();
	a.add(10);
	a.add(10);
	System.out.println(a.contains(10));
	System.out.println(a.indexOf(10));
	System.out.println(a.lastIndexOf(10));
	System.out.println(a.get(1));
	
	
}
}
