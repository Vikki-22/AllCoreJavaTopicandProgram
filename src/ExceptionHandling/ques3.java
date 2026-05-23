package ExceptionHandling;

public class ques3 {
         public static void main(String[] args) {
			try {
				 int []  arr= new int[5];
				 System.out.println(arr[6]);
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println(e);
			}
			finally {
				System.out.println("always execute......");
			}
		}
}
