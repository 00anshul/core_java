package collections;

import java.util.Comparator;

public class trainer{
	String name;
	int id;

	int salary;
	public trainer(String name, int id, int salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	@Override
	public String toString(){
		return id+" "+name+" "+salary;
	}
}
