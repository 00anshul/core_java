package abstarction;

public class abstractclassdriver2 extends abstractcalver1 {
	@Override
	int add(int a, int b) {
		return a+b;
	}
	@Override
	 int sub(int a, int b) {
		return a-b;
	 }
	@Override
	 int mul(int a, int b) {
		return a*b;
	 }
	@Override
	double power(double a,double b) {
		return Math.pow(a, b);
	}
}
