package ExceptionProgram;

public class tryProgram 
{
public static void main(String[] args) {
	System.out.println("Exception Program");
	try {
	int i=10;
	float result=i/0;
	}
	catch (Exception e) {
		System.out.println(e.getMessage());
	}
	finally{
	System.out.println("Succesfully Handled...!");
	}
}
}
