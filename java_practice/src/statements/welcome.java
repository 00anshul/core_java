package statements;
import java.util.Scanner;

public class welcome {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        System.out.println("Welcome");
        char choice = 'y';
        do{
        System.out.println("Do you want another Welcome");
        choice=s.next().charAt(0);
        }
        while(choice!='n');
}
}