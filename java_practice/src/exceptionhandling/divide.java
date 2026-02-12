package exceptionhandling;
import java.util.*;
public class divide {
	public static void main(String[] args) {
		int a;
		int b;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Divident:");
		a=sc.nextInt();
		System.out.println("Enter the Divisor:");
		b=sc.nextInt();
		 do{
			System.out.println("divisor can't be zero enter another number");
			b=sc.nextInt();
		}while(b==0);
		
		System.out.println(a/b);
	}

}
