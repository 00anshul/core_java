package inheritance;

public class cat extends animal {
String name="cat";
cat(){
	System.out.println("cat constructor");
}
static void type() {
	System.out.println("cat type");
}
@Override
void sound() {
	System.out.println("meow");
}
}
