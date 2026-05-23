package ExceptionProgram;

public class trySecProgram 
{
    public static void main(String[] args) {
		try {
			int[] arr=new int[5];
			System.out.println(arr[8]);
			
		}catch (Exception e) {
			System.out.println(e);
		}finally {
			System.out.println("finally run");
		}
	}
}
