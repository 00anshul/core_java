package abstarction;

public class innova extends car{
	void mileage() {
		System.out.println("18 mileage");
	}
	public static void main(String[] args) {
		car c1 = new innova();
		innova c = (innova) c1;
		c1.isSedan="not";
		c1.seats=8;
		System.out.println(c1.getisSedan()+" a sedan and has "+c1.getseats()+" seats");
		c.mileage();
	}
}
