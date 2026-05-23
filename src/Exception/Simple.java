package Exception;

public class Simple 
{
	public static void main(String[] args) 
{
try 
	{
		int a=155;
		int b =35;
		String name="jkgiukty";
		int c=a/b;
		System.out.println("Result ="+c);
		System.out.println(name.charAt(4));
	}
catch (ArithmeticException e) {
	System.out.println(e.getMessage());
	
}

finally {
	System.out.println("Division Program :");
}
}
 
}
