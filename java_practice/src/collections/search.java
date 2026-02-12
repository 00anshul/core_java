package collections;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.ListIterator;
public class search {
	public static void main(String[] args) {
		ArrayList <studemt> s= new ArrayList <>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Add five student data");
		
		for(int i =0 ; i<5;i++) {
			int a = sc.nextInt();
            sc.nextLine();
			String b = sc.nextLine();
			s.add(new studemt(a,b));
		}
		
		System.out.println("enter id to search");
        int id = sc.nextInt();
        
        boolean found = false; 
		ListIterator l = s.listIterator();
		while(l.hasNext()) {
			studemt st = (studemt)l.next(); 
			if(st.sid==id) {
				System.out.println("ID " + id + " (" + st.name + ") is present");
				found = true;
                break;
			}
		}
		if (!found) {
            System.out.println("ID " + id + " not present");
        }

		

}
}
