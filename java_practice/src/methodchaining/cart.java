package methodchaining;

public class cart {
private String name;
private int price;
private int discount;
private int quantity;
public String getName() {
	return name;
}
cart setName(String name) {
	this.name = name;
	return this;
}
public int getPrice() {
	return price;
}
cart setPrice(int price) {
	this.price = price;
	return this;
}
public int getDiscount() {
	return discount;
}
cart setDiscount(int discount) {
	this.discount = discount;
	return this;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}

public static void main(String [] args) {
	cart c= new cart();
	c.setName("shoes").setPrice(2000).setDiscount(10).setQuantity(1);
	System.out.println(c.getName());
	System.out.print(c.getPrice());
}

}
