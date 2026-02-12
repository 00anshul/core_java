package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class example3 {
public static void main(String[] args) {
	ArrayList a = new ArrayList( );
	a.add(12);
	a.add(32);
	a.add(11);
	Iterator i = a.iterator();
//	System.out.println(i.next());
//	System.out.println(i.next());
//	System.out.println(i.next());
	
	while(i.hasNext()) {
		System.out.println(i.next());
	}
	
	ListIterator l = a.listIterator();
	System.out.println(l.next());
	System.out.println(l.previous());
}
}

