package inheritance;

public class dog extends animal{
String name = "dog";
dog(){
	System.out.println("doggy constructor");
}
static void type() {
	System.out.println("doggy type");
}
@Override
void sound() {
	System.out.println("bark");
}
void fetch() {
	System.out.println("doggy fetches stick");
}
}
