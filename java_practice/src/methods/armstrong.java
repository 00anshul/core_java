package methods;
import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    int n= s.nextInt();
    int sum=0;

    while(n!=0){
    int t;
    t=n%10;
    sum=sum+t*t*t;
    n=n/10;
    }
    System.out.println(sum);
    
    }
}
