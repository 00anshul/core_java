package collections;

public class choclate implements Comparable<choclate>{
String name;
int id;
int price;

choclate(String name, int id, int price) {
	super();
	this.name = name;
	this.id = id;
	this.price = price;
}

@Override
public String toString(){
	return id+" "+name+" "+price;
}

@Override
public int compareTo(choclate o) {
	// TODO Auto-generated method stub
	return this.id-o.id;
}
}
