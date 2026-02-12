package funcprog;

public class _4student {
int sid;
String name;
int marks;
public _4student(int sid, String name, int marks) {
	super();
	this.sid = sid;
	this.name = name;
	this.marks = marks;
}
public int getSid() {
	return sid;
}
public String getName() {
	return name;
}
public int getMarks() {
	return marks;
}
@Override
public String toString() {
    return "Student{id=" + sid + ", name='" + name + "', Marks=" + marks + "}";
}


}
