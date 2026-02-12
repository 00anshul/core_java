package funcprog;

import java.util.ArrayList;
import java.util.List;

public class _4example {
public static void main(String[] args) {
	List<_4student> students = new ArrayList<>();
	
	students.add(new _4student(1, "Alice", 80));
    students.add(new _4student(2, "Bob", 52));
    students.add(new _4student(3, "Charlie", 79));
    students.add(new _4student(4, "Diana", 91));
    students.add(new _4student(5, "Ethan", 63));

    students.sort((s1, s2) -> Integer.compare(s1.getMarks(), s2.getMarks()));

    students.forEach(System.out::println);



}
}
