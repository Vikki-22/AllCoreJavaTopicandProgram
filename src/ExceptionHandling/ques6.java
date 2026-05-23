package ExceptionHandling;

public class ques6 {
	public static void main(String[] args) {
		try { 
			try {
				int i=0;
				i=i/0;
			
		} catch (ArithmeticException e) {
			System.out.println(e);
		}
			
		} catch (Exception e) {
			System.out.println("Outer Catch Of try");
		}
	}

}
