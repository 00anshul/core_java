package polymorphism;

public class child extends parent {
	int d=29;
	static void demo() {
		System.out.println("child");
	}
	public static void main(String[] args) {
		demo();
		parent p = new child();
		child c=(child)p;
		p.demo();
		System.out.println(p.d);
		System.out.println(c.d);
		
	}
}
