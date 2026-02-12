package operators;
public class loan {
    public static void main(String[] args) {
        int age =33;
        int salary =35000;
        int cscore=753;
        String elg= (age>21 && age<60 && salary>25000 && cscore>=700)?"Eligible":"Not Eligible";

        System.out.println(elg);
    }
}
