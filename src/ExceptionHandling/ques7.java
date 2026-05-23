package ExceptionHandling;

public class ques7 {
	public static void main(String[] args) {
		
	
	try {
	    try {
	        int a = 10 / 0;
	    } catch (ArithmeticException e) {
	        System.out.println("Handling...");
	        throw e;
	    }
	} catch (Exception e) {
	    System.out.println("Re-thrown caught");
	    System.out.println(e);
	}

}
}
