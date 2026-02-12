package array;
import java.util.Scanner;
public class rotatingright {
    public static void main(String[] args) {
    Scanner s =new Scanner(System.in);
        int[] a=new int[10];
        System.out.println("Enter 10 numbers to sort in ascending order");
        for(int i = 0;i<a.length;i++){
            a[i]=s.nextInt();
        }
        int last=a[a.length-1];

        for(int i = a.length-1;i>0;i--){
                a[i]=a[i-1];
        }
            a[0] = last;
  
        System.out.println("After shifting to right ");
        for(int i = 0;i<a.length;i++){
            System.out.println(+a[i]);
        }
        
        
}

}
