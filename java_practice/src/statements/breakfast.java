package statements;
import java.util.Scanner;
public class breakfast {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a day: ");
        String a = s.nextLine();
        a=a.toLowerCase();
        switch(a){
            case "monday":
                System.out.println("Oats");
                break;
                case "tuesday":
                System.out.println("Again Oats");
                break;
                case "wednesday":
                System.out.println("Yes Oats");
                break;
                case "thursday":
                System.out.println("Sorry but Oats");
                break;
                case "friday":
                System.out.println("no other options but Oats");
                break;
                case "saturday":
                System.out.println("only Oats");
                break;
                case "sunday":
                System.out.println("if you want then Oats");
                break;
                default:
                System.out.println("what day is that");

        }
        
    }
    
}
