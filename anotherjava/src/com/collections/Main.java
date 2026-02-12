package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
public static void main(String[] args) {
	//one way to do it
//	Student s1 = new Student(1, "Ram", "C.S.", 83);
//	Student s2 = new Student(2, "Tom", "M.E.", 81);
//	Student s3 = new Student(3, "Joe", "C.E.", 87);
//	System.out.println(s1);
//	System.out.println(s2);
//	System.out.println(s3);
	
	//another way
//	ArrayList<Student> a1 = new ArrayList<Student>();
//	a1.add(s1);
//	a1.add(s2);
//	a1.add(s3);
	
	
	//another way
//	a1.add(new Student( 1,"Miller","CSE",76));
//	a1.add(new Student( 2,"roy","ECE",85));
	
	
	//System.out.println(getStudentList());

	
	List<Student> a1 = getStudentList();
	
//	for (Student S: s) {
//		System.out.println(S);
//	}
	System.out.println("before Sort:");
	a1.forEach(s->System.out.println(s));
	
	System.out.println("After Sort:");
	Collections.sort(a1,(s1,s2)->{
		return s2.getId()-s1.getId();
		});
	
	a1.forEach(s->System.out.println(s));
	
	Optional <Student>res = a1
			.stream()
			.collect(Collectors
			         .maxBy((s1,s2)
			               ->{return s2.getId()-s1.getId();}));
			
			
	
	
	
}
//another way
	public static List<Student> getStudentList(){
		ArrayList<Student> a1 = new ArrayList<Student>();
		a1.add(new Student( 1,"Miller","CSE",76));
		a1.add(new Student( 2,"Roy","ECE",85));
		return a1;
		
	}
	
}
