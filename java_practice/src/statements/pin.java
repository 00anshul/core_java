package statements;
import java.util.Scanner;
public class pin {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a;
        int pin=45764;
        
        do{
            System.out.println("Enter Pin :");
            a = s.nextInt();
            if(a!=pin){
             System.out.println("Wrong pin");
            }
        }
        while(a!=pin);
        System.out.println("Correct pin");
}
}
