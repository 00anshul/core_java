package operators;
public class attendance {
    public static void main(String[] args) {
        int days=20;
        String estatus=(days/30>=.83)?"Eligible":"Not Eligible";
        System.out.println(estatus);

    }
}
