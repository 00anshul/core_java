package collections;

	public class EMPLOY implements Comparable<EMPLOY>{
	String name;
	int id;
	int salary;

	EMPLOY(String name, int id, int salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}

	@Override
	public String toString(){
		return id+" "+name+" "+salary;
	}

	@Override
	public int compareTo(EMPLOY o) {
		// TODO Auto-generated method stub
		return this.name.compareTo(o.name);
	}

	}


