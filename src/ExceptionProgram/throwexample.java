package ExceptionProgram;

import java.util.Scanner;

public class throwexample {
	
	
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println(" enter the age of human for check eligable or not");
		int age=sc.nextInt();
		if(age<18) {
			throw new ArithmeticException("not eligable");
		}
		
	}

}
