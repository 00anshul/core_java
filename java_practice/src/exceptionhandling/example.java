package exceptionhandling;

public class example {
	int w = 5;
public static void main(String[] args) {
	
	example a = null;
	System.out.println("hii");
	int [] arr = {1,2,3};
	try {
	System.out.println(10/0);
	}
	catch(ArithmeticException e){
		System.out.println("handled");
	}
	try {
	System.out.println(arr[4]);
	}
	catch(ArrayIndexOutOfBoundsException d){
		System.out.println("again handled");
	}
	try {
	System.out.println(a.w);
	}
	catch(NullPointerException n){
		System.out.println("handklllll");
	}
	System.out.println("byy");
}
}
