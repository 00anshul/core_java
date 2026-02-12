package inheritance;

public class Employee {
int eid;
String ename;
int sal;
Employee(int eid){
	this.eid=eid;
}
Employee(int eid,String ename){
	this(eid);
	this.ename=ename;
}
Employee(int eid,String ename,int sal){
	this(eid,ename);
	this.sal=sal;
}
}
