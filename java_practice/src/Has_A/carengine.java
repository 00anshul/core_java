package Has_A;
public class carengine {
    public static void main(String[] args) {
        car c = new car();
        c.getengine().sethp(1200);
        System.out.print(c.getengine().gethp());    }
}
