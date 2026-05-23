package ExceptionHandling;

public class ques1 {
     public static void main(String[] args) {
		int i=20;
		try {
			float ans=i/0;
			System.out.println("ans :" +ans);
		} catch (Exception e) {
			System.out.println(e);
		}
	}
}
