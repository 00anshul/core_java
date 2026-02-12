package operators;
public class student {
    public static void main(String[] args) {
        int sub1=80;
        int sub2=94;
        int sub3=74;
        int total=sub1+sub2+sub3;
        System.out.println(total);
        String status=(sub1 >= 40 && sub2 >= 40 &&sub3>=40)?"pass":"fail";
        System.out.println(status);

        }
}
