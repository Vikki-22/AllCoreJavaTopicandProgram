package Java8Features;

   interface runn {
	public void run();

}

public class test1
{
	public static void main(String[] args) {
		runn n=() ->{
			System.out.println("Hello this is a example of lambda expression....");
		};
		n.run();
	}
	}

