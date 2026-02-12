package methods;
import OOPS.person;


public class TestOtherPackage {
    public static void main(String[] args) {
        person p = new person();

        // p.a ❌
        // p.b ❌
        // p.c ❌
        System.out.println(p.d); // ✔ public only
    }
}
