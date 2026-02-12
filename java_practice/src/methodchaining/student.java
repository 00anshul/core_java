package methodchaining;

public class student {
private String name;
private int rollno;
private int cls;
public String getName() {
	return name;
}
student setName(String name) {
	this.name = name;
	return this;
}
public int getRollno() {
	return rollno;
}
student setRollno(int rollno) {
	this.rollno = rollno;
	return this;
}
public int getCls() {
	return cls;
}
public void setCls(int cls) {
	this.cls = cls;
}
public static void main(String[] args) {
	student s= new student();
	s.setName("asda").setRollno(21).setCls(12);
	System.out.print(s.getName());
}
}
