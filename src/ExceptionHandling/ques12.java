package ExceptionHandling;

public class ques12 {
	public static void main(String[] args) {
		try {
		    try {
		        int a = 10 / 0;
		    } catch (Exception e) {
		        throw new Exception("New Exception", e);
		    }
		} catch (Exception e) {
		    System.out.println(e.getCause());
		}
	}

}
