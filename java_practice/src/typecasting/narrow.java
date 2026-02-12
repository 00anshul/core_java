
// in Java, byte, short, and char always promote to int during arithmetic, so you can’t rely on “automatic narrowing” in those cases.
package typecasting;
public class narrow {
    public static void main(String[] args) {
        byte a = 127;
        short b = 123;
        int c=134;
        long d=353;
        float e=3.2f;
        double f= 234.233;
        char g='A';

        int p= (int)f;
        System.out.println(p);

    }
}
