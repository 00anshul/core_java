package statements;
import java.util.Scanner;

public class vowel
 {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        char at=s.next().charAt(0);
        at=Character.toLowerCase(at);
        if(at=='a'||at=='e'||at=='i'||at=='o'||at=='u')
        {
            System.out.println("vowel");
        }
        else{
            System.out.println("not vowel");
        }

}}