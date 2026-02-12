package funcprog;
import java.util.Arrays;
import java.util.List;

public class _6example {
public static void main(String[] args) {
	//int [] a = {3,43,67,21,88,64,22,76};
	//Arrays.stream(a).filter(x->x%2==1).forEach(System.out::println);
	
	//Arrays.stream(a).filter(x->x%2==1).map(x->x*x).forEach(System.out::println);

	
	 List<String> names = Arrays.asList("Ram","Tom","Roy");

     char target = 'R'; // choose the starting character
     names.stream().filter(x -> x.charAt(0) == target).forEach(System.out::println);

}
}
