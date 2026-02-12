package collections;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class example {
public static void main(String[] args) {
	ArrayList a = new ArrayList();
	a.add(10);
	a.add("ram");
	a.add('M');
	a.add(true);
	
	System.out.println(a);
	
	ArrayList a1 = new ArrayList();
a1.add(0,21);
a1.add(1,"csfd");

System.out.println(a1);

ArrayList a2 = new ArrayList();

a2.addAll(a1);
a2.add("yes");
System.out.println(a2);

a2.removeAll(a1);
System.out.println(a1);
System.out.println(a2);

a2.retainAll(a1);
System.out.println(a1);
System.out.println(a2);


}
}
