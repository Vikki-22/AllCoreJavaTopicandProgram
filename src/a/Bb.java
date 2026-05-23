package a;

public class Bb
{
	//  Same package Different class Access
	 public static void main(String[] args) 
	{
	    Aa ob=new Aa();
	   System.out.println(" Access Specifier Example : ");
	   System.out.println("---------------Same Class--------------");
	   System.out.println();
	   System.out.println(" Access Specifier Example : " ); 
	   ob.p();
	   ob.q();
	   ob.r();
//	   ob.s();    not access private
	   System.out.println("Private method can not we access outside the nono sub class in same package ");
	}
}
