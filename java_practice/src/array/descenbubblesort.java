package array;
import java.util.Scanner;

public class descenbubblesort {
    public static void main(String[] args) {
    Scanner s =new Scanner(System.in);
        int[] a=new int[10];
        System.out.println("Enter 10 number to sort in evens first and odd after ");
        for(int i = 0;i<a.length;i++){
            a[i]=s.nextInt();
        }
        

        for(int i = 0;i<a.length;i++){
            for(int j = 0;j<a.length-1;j++){
                if (a[j]%2!=0){
                int temp=a[j];
                 a[j]=a[j+1];
                 a[j+1]=temp;

                }
            } 
        }   
        System.out.println("After ordering evens first  ");
        for(int i = 0;i<a.length;i++){
            System.out.println(+a[i]);
        }
        
        
    }
    
}
