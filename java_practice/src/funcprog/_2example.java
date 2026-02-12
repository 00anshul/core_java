package funcprog;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class _2example {
public static void main(String[] args) {
	List<Integer> list = Arrays.asList(50,30,0,40,10);
	
//	for(Integer l : list)
//{
//	System.out.println(l);
//}
	
//	list.forEach(n->System.out.println(n));
	
//	Collections.sort(list,(a,b)->a-b);
	
	Collections.sort(list,(a,b)->a.compareTo(b));
	System.out.println(list);
	
	list.sort((a,b)->b-a);
	System.out.println(list);
	
}
}
