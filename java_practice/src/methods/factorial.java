// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package methods;

import java.util.Scanner;

public class factorial {

   public static void main(String[] var0) {
      Scanner s = new Scanner(System.in);
      int n= s.nextInt();
      int fact=1;
      int sum=0;

      for(int i = n; i >1 ; i--) {
         fact = fact*i;
      }
      System.out.println("factorial : "+fact);

      
      int t;
      while(fact!=0){
      int f=1;
      t=fact%10;
      for(int i = t; i >=1 ; i--) {
         f = f*i;
      }
      fact=fact/10;
      sum= sum+f;
      }
    System.out.println("sum of factorial : "+sum);
    }
   }

