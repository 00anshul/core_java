package funcprog;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class _7Employee {
int eid;
String ename;
double salary;
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}

@Override
public String toString() {
    return "Employee{id=" + eid + ", name='" + ename + "', Salary=" + salary + "}";
}
public static void main(String[] args) {
	List<_7Employee> e = new ArrayList<>();
	_7Employee emp1 = new _7Employee();
	 emp1.setEid(101);
     emp1.setEname("Ram");
     emp1.setSalary(70000);
     
     _7Employee emp2 = new _7Employee();
     emp2.setEid(102);
     emp2.setEname("Raj");
     emp2.setSalary(60000);

     // Add to list
     e.add(emp1);
     e.add(emp2);

     // Print all employees
     e.forEach(System.out::println);
     List<_7Employee> sortedAsc = e.stream()
             .sorted(Comparator.comparing(_7Employee::getSalary))
             .collect(Collectors.toList());

     System.out.println("\nSorted by salary (ascending):");
     sortedAsc.forEach(System.out::println);


     
     


}
}
