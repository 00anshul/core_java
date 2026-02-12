package operators;
public class shop {
    public static void main(String[] args) {
        int qscore=7;
        int weight=510;
        String status=(qscore>8 && weight>450 && weight<550)?"Accepted":"Rejected";
        System.out.println(status);
    }
}
