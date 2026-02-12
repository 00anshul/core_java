package methods;
public class recmain {
    public static void main(String[] args) {
        System.out.println("From Main");
        main(10,20);
        main ('k');
    }
    public static void main(int a, int b) {
        System.out.println(a+b);

    }
    public static void main(char c) {
        System.out.println(c);
        
    }
}
