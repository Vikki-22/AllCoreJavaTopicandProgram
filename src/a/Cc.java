package a;

public class Cc extends Aa
{
	//  Same package outside the subclass Access
	 public static void main(String[] args) 
	{
	    Cc ob=new Cc();
	   System.out.println(" Access Specifier Example : ");
	   System.out.println("---------------Same Class--------------");
	   System.out.println();
	   System.out.println(" Access Specifier Example : " ); 
	   ob.p();
	   ob.q();
	   ob.r();
//	   ob.s();
	   System.out.println("Private method can not we access outside the subclass in same package ");
	}
}
