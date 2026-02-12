package Has_A;

public class printing {
	private inkload i;
	printing(){
		if(i==null) {
		 i = new inkload();
		 System.out.println("printing started");
		}
	}
	

}
