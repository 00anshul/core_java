package collections;

import java.util.ArrayList;
import java.util.Collections;

public class choclatedriver {
public static void main(String[] args) {
	ArrayList<choclate> c = new ArrayList<>();
	c.add(new choclate("dairymilk",1,200));
	c.add(new choclate("safari",3,150));
	c.add(new choclate("munch",2,300));
	c.add(new choclate("snickers",7,50));
	c.add(new choclate("5star",4,350));
	for (choclate i : c) {
	System.out.println(i);
	}
	
	System.out.println();
	Collections.sort(c);
	for (choclate i : c) {
		System.out.println(i);
		}
	
	
	
}
}
