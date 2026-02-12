package funcprog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class _5example {
    // static method: prints square of a number
    static void square(int a) {
        System.out.println(a * a);
    }

    // instance method: prints the number directly
    void display(int i) {
        System.out.println(i);
    }

    private String name;

    // no-arg constructor (needed for Supplier)
    public _5example() {
        this.name = "default";
    }

    // one-arg constructor (needed for Function)
    public _5example(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Name: " + name;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(2, 5, 7, 8, 3, 9));

        // print original list
        System.out.println("Original list:");
        list.forEach(System.out::println);

        // static method reference: print squares
        System.out.println("\nSquares:");
        list.forEach(_5example::square);

        // instance method reference: print elements
        System.out.println("\nDisplay using instance method:");
        _5example e = new _5example();
        list.forEach(e::display);

        // constructor reference with Supplier (no-arg)
        Supplier<_5example> f1 = _5example::new;
        _5example obj1 = f1.get();
        System.out.println("\nSupplier result: " + obj1);
        

        // constructor reference with Function (String-arg)
        Function<String, _5example> f2 = _5example::new;
        _5example obj2 = f2.apply("Anshul");
        System.out.println("Function result: " + obj2);
    }
}