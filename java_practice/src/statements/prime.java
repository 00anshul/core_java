package statements;
import java.util.Scanner;

public class prime {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        int a=s.nextInt();
        boolean isprime=true;

        if(a<=1){
            isprime=false;
        }
        else{
            for(int i=2;i<=Math.sqrt(a);i++){
                if(a%i==0){
                    isprime=false;
                    break;
                }
            }
        }
        if(isprime){
            System.out.println("Yes a prime");}
        else{  
            System.out.println("Not a prime");}

}
    
}
