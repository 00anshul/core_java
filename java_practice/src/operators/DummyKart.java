package operators;
public class DummyKart {
    public static void main(String[] args) {
        int dis=0;
        int cartvalue;
        String mem;
        int total;

        cartvalue=3500;
        mem="premimum";
        dis=(mem=="premimum" && cartvalue>3000)?(cartvalue/20):0;
        total = cartvalue-dis;
        
        System.out.println("final amount to pay = "+total);
        System.out.println("Discount applied = "+dis);
    }
    
}
