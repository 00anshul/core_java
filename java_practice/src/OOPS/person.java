package OOPS;


public class person {
   private int a = 1;
   int b = 2;
   protected int c = 3;
   public int d = 4;

     void inside() {
        System.out.println(a + b + c + d);
    }

    public static void main(String[] args) {
        person p = new person();
        p.inside();
    }
}
