package funcprog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class _3example {
public static void main(String[] args) {
	HashMap<Integer,String> map = new HashMap<>();
	map.put(101, "Ram");
	map.put(102, "Bob");
	map.put(103, "Joy");
	map.forEach((k,v)->System.out.println(k+", "+v));
	
	//List <Integer> list = Arrays.asList(23,5,71,82,32,59);
	List <Integer> list = new ArrayList (Arrays.asList(23,5,71,82,32,59));
	list.add(11);
	list.sort((a,b)->a-b);
	System.out.println(list);
	
	//list.removeIf(x->x%2==0);
	//System.out.println(list);
	
	list.replaceAll(x->x*3);
	System.out.println(list);
	
	list.replaceAll(x->(x%2==0)?0:x);
	System.out.println(list);
	
	List <String> l = new ArrayList (Arrays.asList("java","python","tommy","coll"));
//	l.replaceAll(x->(x.toUpperCase()));
	
//	l.replaceAll(x->(x.length()>4)?x.substring(0,3) :x);
	
	l.replaceAll(x->x.replace('a', '*'));
	
	System.out.println(l);
	

}
}
