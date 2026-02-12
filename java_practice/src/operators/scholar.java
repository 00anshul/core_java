package operators;
public class scholar {
    public static void main(String[] args) {
        int marks=86;
        double fi=250000;
        String sq="yes";
        String ncc="no";
        String elg=(marks>=85 && fi<300000 && (sq=="yes" || ncc=="yes"))?"Eligible":"Not Eligible";
        System.out.println(elg);
    }
}
