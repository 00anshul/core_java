package exceptionhandling;

public class agecheck {
public static void sagecheck(int a) throws InvalidAgeException {
	if(a>=18) {
		System.out.println("fine");}
		else
		{
			throw new InvalidAgeException("underage");
		}
	}

public static void main(String[] args) {
	int age=16;
	try {
		sagecheck(age);
		
	} catch (InvalidAgeException e) {
		System.out.println(e.getMessage());
	}
	finally {
		System.out.println("final");
	}
	
	
}
}
