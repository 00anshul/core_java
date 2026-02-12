package exceptionhandling;

public class example3 {
public static void main(String[] args) {
	int a=23;
	int b=0;
	
	try {
		int c=a/b;
		System.out.println(c);
	}
	finally {
		System.out.println("finally");
	}
}
}
