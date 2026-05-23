package ExceptionHandling;

public class ques2 {
	public static void main(String[] args) {
		int[] a=new int[5];
		int b=0;
		try {
			System.out.println(20/b);
			System.out.println(a[7]);
			
			
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
		catch (ArithmeticException e) {
			System.out.println(e);
		}
		
	}

}
