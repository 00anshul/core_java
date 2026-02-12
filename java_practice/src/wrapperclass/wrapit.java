package wrapperclass;

public class wrapit {
public static void main(String[] args) {
	Integer a = 10;
	int b = 20;
	Integer c = b;
	int d = c;
	
	System.out.println(a);
	System.out.println(b);
	
	System.out.println(c==b);//reference comparison
	System.out.println(a==c);//reference comparison
	
	System.out.println(c.equals(b)); //value
	
	String s = "123";
	int q = Integer.parseInt(s);
	Integer w = Integer.parseInt(s);
	
	int r =23;
	String  t = String.valueOf(r);
	System.out.println(t);
	
	Integer y =98;
	String  u = Integer.toString(r);
	System.out.println(u);
	
	
}}	