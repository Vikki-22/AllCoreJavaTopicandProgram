package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ques14 {
	public static void main(String[] args) {
		System.out.println("enter your number........");
        Scanner sc = new Scanner(System.in);
        try {
            int x = sc.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input!     pls enter correct data type value........");
            System.out.println(e);
        }
    }

}
