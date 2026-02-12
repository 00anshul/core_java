package inheritance;

public class derive extends base{
	static {
		System.out.println("child static block");
	}
	static void test() {
		System.out.println("child static method");
	}
public static void main(String[] args) {
	
	//.test();
	base.demo();
}
}
