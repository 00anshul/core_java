package statements;
import java.util.Scanner;

public class prime2 {
public static void main(String[] args) {
    
        Scanner s = new Scanner(System.in);
        int a=s.nextInt();
        int c=0;
        int num=2;
        while(c<a)
        {
            boolean isPrime = true;

            for(int j=2;j<=Math.sqrt(num);j++)
            {
                if(num%j==0)
                {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(num);
                c++;
            }
            num++;

        }
        
}
}