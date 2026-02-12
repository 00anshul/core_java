package OOPS;
import java.util.Scanner;
public class house {
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    house h1 = new house();
    house h2=h1;
    house h3 = h2;
    System.out.println(h1);
    System.out.println(h2);
    System.out.println(h3);
    
    }
}
