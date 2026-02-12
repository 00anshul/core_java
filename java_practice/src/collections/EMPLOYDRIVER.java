package collections;

import java.util.ArrayList;
import java.util.Collections;

public class EMPLOYDRIVER {
public static void main(String[] args) {
	ArrayList<EMPLOY> c = new ArrayList<>();
	c.add(new EMPLOY("RAM",101,20000));
	c.add(new EMPLOY("TOM",301,150000));
	c.add(new EMPLOY("BOB",201,3000));
	c.add(new EMPLOY("ROY",701,50000));
	c.add(new EMPLOY("JOE",401,35000));
	for (EMPLOY i : c) {
	System.out.println(i);
	}
	
	System.out.println();
	Collections.sort(c);
	for (EMPLOY i : c) {
		System.out.println(i);
		}
	
	
	
}
}
