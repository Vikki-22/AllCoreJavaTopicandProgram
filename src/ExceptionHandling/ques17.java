package ExceptionHandling;

import java.util.Scanner;

public class ques17 {
	public static void main(String[] args) {
		System.out.println("Enter Theb Value of no.......");
        try (Scanner sc = new Scanner(System.in)) {
            int x = sc.nextInt();
            System.out.println("Value: " + x);
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

}
