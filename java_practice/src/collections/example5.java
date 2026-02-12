package collections;

import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class example5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LinkedList <employee> e= new LinkedList <>();
		e.add(new employee(101,"ram"));
		e.add(new employee(102,"tom"));
		e.add(new employee(103,"bob"));
		e.add(new employee(104,"joe"));

		System.out.println("enter id to remove");
        int id = sc.nextInt();
        
        boolean found = false;
		ListIterator i = e.listIterator();
		while(i.hasNext()) {
			employee ee = (employee) i.next();
			if(ee.empid==id) {
				
				i.remove();
				System.out.println(id + ee.name  +" removed");
				found = true;
                break;
			}
		}
		if(!found) {
			System.out.println("no one with id "+id);
		}
		
		
	}

}
