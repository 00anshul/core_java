package allatonce;
import java.io.*;

class ReportSaver {
    public static void saveToFile(String data) throws IOException {
        FileWriter fw = new FileWriter("report.txt");
        fw.write(data);
        fw.close();
    }
}
