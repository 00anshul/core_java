package collections;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class student {
public static void main(String[] args) {
	Queue q = new LinkedList<>();
	q.add(10);
	q.offer(20);
	q.add(30);
	q.offer(40);
	System.out.println(q);	
	q.poll();
	System.out.println(q);
	q.remove(30);
	System.out.println(q);
	
	System.out.println(q.element());
	System.out.println(q.contains(30));
	
	Queue w = new ArrayDeque<>();
	w.remove();
	System.out.println(w);
	
}

}
