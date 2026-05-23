package FILEHandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;

public class Task1 {
 public static void main(String[] args) {
	 
	 File n= new File("C:\\JAVA_PROGRAM\\eclipse\\JAVA CC PROGRAM ECLIPSE\\OOps\\src\\FILEHandling\\hello.txt");
	  try {
		if(n.createNewFile()) {
			System.out.println("create file successfully");
		}
	} catch (IOException e) {
		System.out.println("already exist");
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
