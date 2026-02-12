package objectclass;
import java.lang.Object;
public class student {
int sid;
String name;
student(int sid,String name){
	this.sid=sid;
	this.name=name;
}
@Override
public String toString() {
	return sid+","+name;
	
}
@Override
public boolean equals(Object o) {
	student s = (student)o;
	return this.sid==s.sid;
	
}
@Override
public int hashCode() {
	return sid+name.hashCode();
}
public static void main(String[] args) {
	student s1 =  new student(7,"ff");
	student s2 = new student(7, "ff");
	
	System.out.println(s1);
	System.out.println(s2.toString());
	
	System.out.println(s1.equals(s2));
	System.out.println(s1==s2);
	
	System.out.println(s1.hashCode());
	System.out.println(s2.hashCode());
	
	System.out.println(s1.getClass().getName());
	System.out.println(s1.getClass().getSimpleName());
}
}
