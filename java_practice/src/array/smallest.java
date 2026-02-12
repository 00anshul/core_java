package array;
import java.util.*;
public class smallest {
    public static void main(String[] args) {
    Scanner s =new Scanner(System.in);
        int[] a=new int[10];
        for(int i = 0;i<a.length;i++){
            a[i]=s.nextInt();
        }
    int small=a[0];

        for(int i = 0;i<a.length;i++){
            if(small>a[i])
            {
                small=a[i];
            }
        }
       System.out.println(small);         
            
        
    }
}
