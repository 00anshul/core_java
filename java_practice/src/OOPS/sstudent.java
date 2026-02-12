package OOPS;
public class sstudent {
    int sid;
    String name;
    sstudent(int sid,String name){
        this.sid=sid;
        this.name=name;
        }
    public static void accept(sstudent s1){
System.out.println(s1.sid);
System.out.println(s1.name);
    }
    public static void main(String[] args) {
        sstudent s1 = new sstudent(101, "hho");
    accept(s1);
    }

}
