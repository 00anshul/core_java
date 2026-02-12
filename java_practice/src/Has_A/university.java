package Has_A;

public class university {
private Course[] courses;

public void showcourse() {
	if(courses==null) {
		courses  = new Course[] {
				new Course("AI"),
				new Course("ML")
		};
	}
	
	for(Course c : courses ) {
		System.out.print(c.getName());
	}
}
}
