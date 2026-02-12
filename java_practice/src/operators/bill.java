package operators;
public class bill {
    public static void main(String[] args) {
        double total=4756;
        int people =5;
        double gst;
        double pp;
        gst=4756*0.18;
        total = total +gst;
        pp = total/people;
        System.out.println(total);
        System.out.println(pp);


    }
}
