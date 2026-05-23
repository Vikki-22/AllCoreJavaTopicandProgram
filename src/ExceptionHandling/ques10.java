package ExceptionHandling;

import java.io.FileReader;

public class ques10 {
      public static void main(String[] args) {
		try {
			 FileReader  n= new FileReader("mahi.txt");
		} catch (Exception e) {
			throw new RuntimeException("RUntime exception convert"); 
		}
		finally {
			System.out.println("convert checked to unchecked exception....");
		}
	}
}
