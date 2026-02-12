package statements;
import java.util.*;
public class menu {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String c;
        do{
            System.out.println("Menu:\nPLAY\nEXIT");
        c=s.nextLine();
        }
    while(!c.equals("EXIT")&&!c.equals("exit"));

    }
    
}
