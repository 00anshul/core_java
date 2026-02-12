package inheritance;

public class child extends parent {
public static void main(String[] args) {
	demo();
	System.out.println(a);
	child c = new child();
	System.out.println(c.b);
	c.demo1();
}
}
