package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class ques13 {
	 public static void main(String[] args) {
	        try {
	            FileReader fr = new FileReader("abc.txt");
	        } catch (FileNotFoundException e) {
	            System.out.println("File not found");
	            System.out.println(e);
	        }
	    }

}
