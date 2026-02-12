package inheritance;

public class student1 extends person1{
static String name="heyyy";
int cost = 290;
public static void main(String[] args) {
	System.out.println(name);
	
	student1 s = new student1();
	s.display();
}
void display() {
	System.out.print(super.name);
	System.out.println(super.cost);
	System.out.println(cost);
}
}
