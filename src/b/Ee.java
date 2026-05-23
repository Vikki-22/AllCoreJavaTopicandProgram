package b;

import a.Aa;

public class Ee extends Aa
{
//  Same package outside the subclass Access
	 public static void main(String[] args) 
	{
	    Ee ob=new Ee();
	   System.out.println(" Access Specifier Example : ");
	   System.out.println("---------------Same Class--------------");
	   System.out.println();
	   System.out.println(" Access Specifier Example : " ); 
//	   ob.p();
	   System.out.println("Default method can not we access outside the sub class in other package ");
	   ob.q();
	   ob.r();
	   
//	   ob.s();
	   System.out.println("Private method can not we access outside the sub class in other package ");
	}
}
