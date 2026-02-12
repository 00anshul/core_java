package statements;
import java.util.Scanner;

public class number {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        int a=s.nextInt();
        if(a>0){
            System.out.println("positive");
        }
        else if(a<0){
            System.out.println("negative");
        }
        else if(a==0){
            System.out.println("0");
        }

}}