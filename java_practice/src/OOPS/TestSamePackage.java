package OOPS;


public class TestSamePackage {
    public static void main(String[] args) {
        person p = new person();

        // p.a ❌ private
        System.out.println(p.b); // ✔ default
        System.out.println(p.c); // ✔ protected
        System.out.println(p.d); // ✔ public
    }
}
