package statements;
import java.util.Scanner;

public class pswdstrength {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        String a = s.nextLine();
        if(a.length()<6){
            System.out.println("weak password");
        }
        else if(a.length()>6 && a.length()<10)
        {
            System.err.println("Good password");
        }
        else if(a.length()>10)
        {
            System.err.println("Strong password");
        }


}}