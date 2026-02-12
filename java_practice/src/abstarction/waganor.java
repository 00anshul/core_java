package abstarction;

public class waganor extends car {

void mileage() {
	System.out.println("25 mileage");
	
}
public static void main(String[] args) {
	car c1 = new waganor();
	waganor c =  (waganor) c1;
	c1.isSedan="not";
	c1.seats=5;
	System.out.println(c1.getisSedan()+" a sedan and has "+c1.getseats()+" seats");
    c.mileage();
}

}
