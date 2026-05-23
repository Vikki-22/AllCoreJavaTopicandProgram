package ExceptionHandling;

public class ques5 {
	public static void main(String[] args) {
		int a=0;
		try {
			a=a/0;
		} catch (ArithmeticException |NullPointerException e) {
			System.out.println(e);
		}
		
	}

}
