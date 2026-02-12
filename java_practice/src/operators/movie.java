package operators;
public class movie {
    public static void main(String[] args) {
        int tprice=250;
        int age=22;
        double finalp = (tprice==250 && age>12 && age<60)?(tprice-(tprice*0.3)):tprice;
        System.out.println(finalp);
    }
}
