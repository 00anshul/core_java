package objectclass;

import java.util.Arrays;

//Concat(),length(),charAt(),startsWith(),endsWith(),toUpperCase(),trim(),split(),replace()
public class stringyy {
public static void main(String[] args) {
	String s1="java";
	String s2=s1;
	String s3 = new String("java");
	
	System.out.println(s1);
	System.out.println(s2);
	System.out.println(s3);
	
	System.out.println(s1==s2);
	System.out.println(s1==s3);
	System.out.println(s1.equals(s3));
	
	s1="ccc";
	System.out.println(s1==s2);
	
	String a="Hippopotamus";
	String b="Terasaurus";
	String c="hippopotamus";
	String d="  zetamaneucolie   ";
	String e="albarocetmekoe";
	
	System.out.println(a.compareTo(b));
	System.out.println(a.compareTo(c));
	System.out.println(a.compareToIgnoreCase(c));
	System.out.println(d.compareTo(e));
	
	char [] c1 = {'s','e','w','e','w','e'}; 
	String f = new String(c1);
	System.out.println(f);
	
	System.out.println(a.concat(b));
	System.out.println(d.length());
	System.out.println(c.charAt(4));
	System.out.println(e.startsWith(f));
	System.out.println(e.endsWith(e));
	System.out.println(c.toUpperCase());
	System.out.println(d.toLowerCase());
	System.out.println(d.trim());
	String [] j = d.split("e");
	System.out.println(Arrays.toString(j));
	System.out.println(e.replace('t', 'x'));
	
}
}
