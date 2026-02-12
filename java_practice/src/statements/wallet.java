package statements;
import java.util.Scanner;

public class wallet {
    public static void main(String[] args) {
         Scanner s = new Scanner(System.in);
         Double t = 10000.0;
         Double a;
         do{
            System.out.println("You have "+t+" in balance how much do u wanna take out");
            a=s.nextDouble();
            t=t-a;
            System.out.println("Balance left "+t);

         }while(t!=0);
         
         System.out.println("haa u ran outta money ");
        

    }
    
}
