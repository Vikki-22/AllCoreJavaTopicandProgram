package ExceptionHandling;

class ab{
	void show () throws Exception{
		System.out.println("parents class Exception Method");
	}
}

class bv extends ab{
	void show () throws ArithmeticException{
		
		System.out.println("child class Exception Method");
	}
}



public class ques18 {
          public static void main(String[] args) {
			ab n= new bv();
			try {
				n.show();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
}
