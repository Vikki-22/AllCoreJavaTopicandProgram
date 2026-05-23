package b;

import a.A;

public class D 
{
	
		public static void main(String[] args) {
			
			
			 A obj=new A();
//				System.out.println(" Default    :"+obj.p);    Because Default can not be access into the other package class
				System.out.println(" Public     :"+obj.q);
//				System.out.println(" Protected  :"+obj.r);    Because protected can not be access into the other package class
//				System.out.println(" Private    :"+obj.s);     Because private can not be access into the other package class
		}
}
