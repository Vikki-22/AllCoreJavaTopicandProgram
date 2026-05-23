package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

class AgeException extends Exception {
    AgeException(String msg) {
        super(msg);
    }
}

public class ques16 {
    public static void main(String[] args) {

        int age = 0;   
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter your age:");
            age = sc.nextInt();

            // Business logic
            if (age < 18) {
                throw new AgeException("Not eligible");
            } else {
                System.out.println("Eligible");
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input!");
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}