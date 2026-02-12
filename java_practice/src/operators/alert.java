package operators;
public class alert {
    public static void main(String[] args) {
        int dl=2048;
        int duse= 1500;
        String send=(duse>dl*0.9)?"Alert":"No Alert";
        System.out.println(send);

    }
}
