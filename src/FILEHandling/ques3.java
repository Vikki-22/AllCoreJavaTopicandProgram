package FILEHandling;

import java.io.FileWriter;
import java.io.IOException;

public class ques3 {
        public static void main(String[] args) {
        	String path ="C:\\JAVA_PROGRAM\\eclipse\\JAVA CC PROGRAM ECLIPSE\\OOps\\vikki.txt";
        	String data ="Hi I am Vikki Chandrawanshi";
			try {
				FileWriter ff=new FileWriter(path);
				ff.write(data);
				System.out.println("Write Successfully...");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
}
