package abstarction;

public class city extends car{
	void mileage() {
		System.out.println("12 mileage");
	}
	public static void main(String[] args) {
		car c1 = new city();
		city c = (city) c1;
		c1.isSedan="yes";
		c1.seats=5;
		System.out.println(c1.getisSedan()+" a sedan and has "+c1.getseats()+" seats");
		c.mileage();
	}
}
