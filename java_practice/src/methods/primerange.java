package methods;
import java.util.Scanner;

public class primerange {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int a = s.nextInt();
        int z = s.nextInt();

        for (int i = a; i < z; i++) {
            int j;
            for (j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    break; 
                }
            }
            if (i > 1 && j > Math.sqrt(i)) {
                System.out.println(i); 
            }
        }
    }
}