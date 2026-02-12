package collections;


public class biryani  {
int price;
int id;
public biryani(int price, int id) {
	super();
	this.price = price;
	this.id = id;
	
}
@Override
public String toString() {
    return "[id=" + id + ", price=" + price + "]";
}

}
