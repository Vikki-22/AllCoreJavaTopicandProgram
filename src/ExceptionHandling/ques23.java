package ExceptionHandling;

public class ques23 {
    public static void main(String[] args) {
		try {
			int i =5;
			int p=i/0;
			int[ ] arr= new int[5];
			arr[6]=90;
			
		} catch (ArithmeticException e) {
		   System.out.println("Error divide zero");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Envalid array index");
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Program execute successfully..........");
	}
}
