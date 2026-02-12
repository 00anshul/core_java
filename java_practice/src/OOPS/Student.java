package OOPS;


public class Student extends person {
    void test() {
        // System.out.println(a); ❌ private
        // System.out.println(b); ❌ default
        System.out.println(c); // ✔ protected (via inheritance)
        System.out.println(d); // ✔ public
    }
}
