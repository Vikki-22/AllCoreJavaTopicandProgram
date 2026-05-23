package ExceptionHandling;

public class ques8b {
       public static void main(String[] args) {
		 try {
			 int[] arr=new int[5];
			 arr[5]=50;
			 
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		 System.out.println("Unchecked exception");
	}
}
