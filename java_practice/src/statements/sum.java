package statements;
import java.util.Scanner;
public class sum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int sum=0;
        for(int i=0;i<=a;i++){
            sum += a%10;
            a=a/10;
        }
        System.out.println(sum);

    }
}
