package inheritance;


public class Student2 extends Person2 {
int sid;
Student2(String name,int sid){
super(name);
this.sid=sid;
}
//constructor
Student2(){
	this("hgg",12);

}
}
