package objectclass;
//default size 16 
public class stringbuffer {
public static void main(String[] args) {
	StringBuffer a = new StringBuffer ("caramel");
	
	System.out.println(a.capacity());
	System.out.println(a.length());
	System.out.println(a.append("popcorn"));
	System.out.println(a.insert(7, " "));
	System.out.println(a.reverse());
	System.out.println(a.charAt(5));
	System.out.println(a.indexOf("l"));
	System.out.println(a.lastIndexOf("p"));
	System.out.println(a.delete(0,4));
	System.out.println(a.deleteCharAt(7));
	System.out.println(a.replace(3, 10, "corn caramel" ));
	a.setCharAt(7, 'O');
	System.out.println(a);
}
}
