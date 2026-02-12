package inheritance;

public class Sub extends Super {
	
	public static void main(String[] args) {

		Super.Big();
		//Super.big(); cant call non static with super
		//Super.Small(); cant call any method of child class with super
		//Super.small();
		Sub s = new Sub();
		//child object can call all
		s.Big();//static can be called with object of child
		s.big();//non static must be called with child obj
		s.Small();//static can be called with child obj
		s.small();//non static must be called with child obj
		Super a = new Sub();
		//obj from parent reference
		a.Big();//usual
		a.big();//usual
		//a.Small();cant call 
		//a.small();cant call
		}
	static void Small() {
		System.out.println("static sub here");
	}
	void small() {
		System.out.println("sub here");
	}
	
}
