package b;

import a.Aa;

public class Dd 
{
//  Same package outside the subclass Access
	 public static void main(String[] args) 
	{
	    Aa ob=new Aa();
	   System.out.println(" Access Specifier Example : ");
	   System.out.println("---------------Same Class--------------");
	   System.out.println();
	   System.out.println(" Access Specifier Example : " ); 
//	   ob.p();
	   System.out.println("Default method can not we access outside the non sub class in other package ");
	   ob.q();
//	   ob.r();
	   System.out.println("Protected method can not we access outside the non sub class in other package ");
//	   ob.s();
	   System.out.println("Private method can not we access outside the non sub class in other package ");
	}
}
