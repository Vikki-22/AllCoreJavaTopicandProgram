package ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

import MAP.main;

public class ques8a {
	public static void main(String[] args) {
		try {
			FileReader p=new FileReader("ab.txt");
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("checked example");
		}
	}

}
