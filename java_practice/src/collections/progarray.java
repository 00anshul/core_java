package collections;

import java.util.ArrayList;

public class progarray {

public static void main(String[] args) {
	ArrayList a = new ArrayList();
	a.add(10);
	a.add("ram");
	a.add('M');
	a.add(true);
	a.add(new studemt (101,"ram"));
	System.out.println(a);
}
}
