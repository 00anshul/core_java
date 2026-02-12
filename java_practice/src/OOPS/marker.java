package OOPS;

public class marker {
     marker(){
        System.out.println("in constructor");
     }
     static{
        System.out.println("in static");
     }
     public static void main(String[] args) {
        System.out.println("in main");
        marker m=new marker();
     }
}
