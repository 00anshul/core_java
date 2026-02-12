package array;
import java.util.Scanner;
public class rotateleft {
    public static void main(String[] args) {
    Scanner s =new Scanner(System.in);
        int[] a=new int[10];
        System.out.println("Enter 10 numbers to sort in ascending order");
        for(int i = 0;i<a.length;i++){
            a[i]=s.nextInt();
        }
        int first=a[0];


        for(int i = 0;i<a.length-1;i++){
                a[i]=a[i+1];
        }
            a[a.length-1] = first;
  
        System.out.println("After shifting to left ");
        for(int i = 0;i<a.length;i++){
            System.out.println(+a[i]);
        }
        
        
}

}
