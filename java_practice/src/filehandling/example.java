package filehandling;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


public class example {
public static void main(String[] args) throws IOException{
	//way to create folder and sub folder
	File f = new File("C:\\Filehandling\\prog");
	f.mkdir();
	
	//another way to create sub folder
	File f1 = new File(f,"practice");
	f1.mkdirs();	
	
	//to create file
	File f2 = new File(f1,"sample.java");
	f2.createNewFile();
	File f3 = new File(f1,"example.java");
	f3.createNewFile();
	File f4 = new File(f1,"test.java");
	f4.createNewFile();
	
	System.out.println(f.getAbsolutePath());
	System.out.println(f1.getAbsolutePath());
	System.out.println(f2.getAbsolutePath());
	File [] folder = f1.listFiles();
	if(folder!=null) {
		for(File fa:folder) {
			System.out.println(fa.getName());
		}
		
	}
	
	File f5 = new File(f1,"write.txt");
	f5.createNewFile();
	
	FileWriter fw = new FileWriter(f5); 
	fw.write("hello");
	fw.write("\n");
	fw.write("gooday");
	fw.close();
	
	File f6 = new File(f1,"file.java");
	f6.createNewFile();
	
	BufferedWriter bw = new BufferedWriter(new FileWriter(f6));
	bw.write("class file{\n");
	bw.write("int age = 10;");
	bw.newLine();
	bw.write("String name = tom;\n}");
	bw.write("public static void main(String[] args){\n}");
	bw.close();
	
	BufferedReader br = new BufferedReader(new FileReader(f6));
    String line;
    while ((line = br.readLine()) != null) {
        System.out.println(line);
    }
        
    
        File f7 = new File(f1,"num.txt");
    	f7.createNewFile();
    	FileWriter fw1 = new FileWriter(f7); 
    	fw1.write("674876");
    	fw1.close();
    	
    	FileReader fr = new FileReader(f7);
    	int read;
    	while((read=fr.read())!=-1) {
    		System.out.println((char)read);
    	}
    	fr.close();
    	f7.delete();
	
	}
}
