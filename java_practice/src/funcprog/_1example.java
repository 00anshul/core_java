package funcprog;

public class _1example{
public static void main(String[] args) {
//	_1calci c = () ->System.out.println("hello");
//	c.add();
	
//	_1calci c = () ->"hello";
//	System.out.println(c.demo());
	
//	_1calci c = (x) -> System.out.println(x);
//	c.test(1);
	
//	_1calci c = (x) -> x*x;
//	System.out.println(c.here(5));
	
	_1calci c = (x,y) -> System.out.println(x+y);
	c.clean(2, 3);
	
//	_1calci c = (x,y) -> x+y;
//	System.out.println(c.pew(2,3));
	
	}
}
