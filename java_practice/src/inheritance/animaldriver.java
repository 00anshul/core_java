package inheritance;

public class animaldriver {
public static void main(String[] args) {
	dog dg = new dog();//implicit up casting casting by compiler
	animal a = (animal)dg;
	
	cat ct = new cat();
	animal b = (animal)ct;
	
	animal.type();
	a.sound();
	//a.fetch(); not possible
	
	if(a instanceof dog) {
		dog d = (dog)a;//explicit down casting
		d.type();
		d.fetch();
	}
	else {
		cat c = (cat)b;
		c.sound();
	}
	
	animal qw = new animal();
	
	cat er = (cat)qw;
	
	
}
}
