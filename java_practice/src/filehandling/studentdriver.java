package filehandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class studentdriver  {
public static void main(String[] args) throws Exception{
	student s = new student(106, "tom");
	
	FileOutputStream fs = new FileOutputStream("student.txt");
	ObjectOutputStream os = new ObjectOutputStream(fs);
	os.writeObject(s);
	os.close();
	fs.close();
	System.out.println();
	FileInputStream fis = new FileInputStream("student.txt");
	ObjectInputStream ois = new ObjectInputStream(fis);
	
	student ss = (student) ois.readObject();
	System.out.println(ss.stuid);
	System.out.println(ss);
	
}
}
