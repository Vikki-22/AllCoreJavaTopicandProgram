package ExceptionHandling;

public class ques19 {

	public ques19() {
		try {
			int i=0;
			System.out.println(20/i);
		} catch (Exception e) {
			System.out.println(e);
		}
	}
	public static void main(String[] args) {
		ques19 ob=new ques19();
	}
      
}
