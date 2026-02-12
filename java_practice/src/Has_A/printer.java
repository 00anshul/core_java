package Has_A;

public class printer {
private poerunit p = new poerunit();
private printing p1;


void startprinter() {
	System.out.println("printer started");
}
void print() {
	if(p1==null) {
		p1=new printing();
	}
}
}
