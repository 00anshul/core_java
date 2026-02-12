package collections;
import java.util.Vector;
import java.util.*;
public class customerdriver {
public static void main(String[] args) {
	Vector<customer> v =new Vector<>();
	v.add(new customer(101,"ram",314289438));
	v.add(new customer(102,"tom",904738233));
	v.add(new customer(103,"rob",293480923));
	v.add(new customer(104,"roy",359743775));
	v.add(new customer(105,"bob",564764828));
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter name to remove");
	String s = sc.nextLine();
	
	ListIterator l = v.listIterator();
	
	Boolean found = false;
	while(l.hasNext()) {
		customer c = (customer)l.next();
		if(s.equals(c.cname)) {
			l.remove();
			System.out.println(s+" removed");
			found=true;
			break;
		}
	}
	if(!found) {
		System.out.println(s+" not here");
	}
	
	ListIterator l1 = v.listIterator();
	System.out.println("rest customers");
	while(l1.hasNext()) {
		customer c = (customer)l1.next();
		System.out.println(c.cid+" "+c.cname+" "+c.no);
	}
	
}
}
