package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class trainerdriver {
public static void main(String[] args) {
	ArrayList<trainer> c = new ArrayList<>();
	c.add(new trainer("RAM",101,20000));
	c.add(new trainer("TOM",301,150000));
	c.add(new trainer("BOB",201,3000));
	c.add(new trainer("ROY",701,50000));
	c.add(new trainer("JOE",401,35000));
	
	for (trainer i : c) {
		System.out.println(i);
		}
		
		System.out.println();
		Collections.sort(c,new newtrainer());
		for (trainer i : c) {
			System.out.println(i);
			}
		
		
}
}
