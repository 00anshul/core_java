package inheritance;
import java.util.*;
public class uberdriver  {
public static void main(String[] args) {
	System.out.println("select one:"+"\n1:"+"\n2:"+"\n3:");
	int c;
	Scanner s = new Scanner(System.in);
	c= s.nextInt();
	
	if(c==1) {
		uber a = new mini();
	}
	else if(c==2){
		uber a = new sedan();
	}
	else if(c==3){
		uber a = new luxury();
	}
}
}
