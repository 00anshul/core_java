package OOPS;

public class emplyee {
    int id;
    emplyee(int id){
        this.id = id;
        System.out.println(id);
    }
    public static void main(String[] args) {
        emplyee e1 = new emplyee(12);
        System.out.println(e1.id);
    }
}
