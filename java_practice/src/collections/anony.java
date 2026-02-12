package collections;

public abstract class anony implements calci {
public static void main(String[] args) {
	calci c = new calci() {

		@Override
		public int add(int a, int b) {
			
			return a+b;
		}

		@Override
		public void printeven(int a, int b) {
			for(int i=a;i<b;i++) {
				if(i%2==0) {
				System.out.println(i);}
		}	
		}};
		
		
	int z = c.add(2,5);
	System.out.println(z);
	System.out.println();
	c.printeven(1, 20);
}
}
