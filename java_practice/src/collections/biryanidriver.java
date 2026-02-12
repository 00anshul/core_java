package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import java.util.TreeSet;

class SortbyId implements Comparator<biryani> {
@Override
public int compare(biryani o1, biryani o2) {
    return o1.id - o2.id;
}
}

class SortbyPrice implements Comparator<biryani> {
@Override
public int compare(biryani o1, biryani o2) {
    return o1.price - o2.price;
}
}

public class biryanidriver {
public static void main(String[] args) {
	TreeSet<biryani> b = new TreeSet<>(new SortbyId());
	b.add(new biryani(400,01));
	b.add(new biryani(300,02));
	b.add(new biryani(450,05));
	b.add(new biryani(500,04));
	b.add(new biryani(600,03));
	for(biryani q : b) {
	System.out.println(q);}
	
	
	
	List<biryani> a = new ArrayList<>(b);
	Collections.sort(a,new SortbyPrice());
	
	System.out.println();
//	ListIterator i =  a.listIterator();
//	while(i.hasNext()) {
//		System.out.println(i.next());
//	}

	for(biryani w : a) {
		System.out.println(w);}

}
}
