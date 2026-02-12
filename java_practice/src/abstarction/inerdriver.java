package abstarction;

public class inerdriver implements interbase1,interbase2,interbase3{
	@Override
	public int add(int a, int b) {
		return a+b;
	}
	@Override 
	public int sub(int a, int b) {
		return a-b;
	 }
	@Override
	public int mul(int a, int b) {
		return a*b;
	 }
	@Override
	public double power(double a,double b) {
		return Math.pow(a, b);
	}
	@Override
	public double square(double a) {
		return a*a;
	 }
	public static void main(String[] args) {
		inerdriver d = new inerdriver();
		System.out.println(d.add(5, 3));
		System.out.println(d.sub(5, 3));
		System.out.println(d.power(5, 3));
		System.out.println(d.mul(5, 3));
		System.out.println(d.square(5));
		}
}
