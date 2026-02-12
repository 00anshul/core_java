package statements;
import java.util.Scanner;

public class speed {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        if(a<30){
            System.out.println("ok");
        }
        else if(a<60)
        {
            System.out.println("not very fast");
        }
        else if(a<90)
        {
            System.out.println("thats fast");
        }
        else if(a<120)
        {
            System.out.println("very fast");
        }
        else if(a<150)
        {
            System.out.println("zoooooom");
        }
        else if(a<200)
        {
            System.out.println("where do u wanna go that fast");
        }
        else if(a<250)
        {
            System.out.println("are sure u are ok");
        }
        else if(a<300)
        {
            System.out.println("bro caaalmm doowwnnn");
        }
        else if(a>300)
        {
            System.out.println("u must be in aiiiirrrr");
        }



}}