package PRAC_OOP;

public class allshape {
	 public static void main(String args[])
	 {
		 
		 rectangle ob1=new rectangle(5, 10);
	     circle ob2= new circle(7);
	     triangle ob3= new triangle(5, 10, 15);
	     
	     System.out.println("rectangle =");
	     System.out.println(ob1.area());
	     System.out.println(ob1.perimeter());
	     
	     System.out.println("circle =");
	     System.out.println(ob2.area());
	     System.out.println(ob2.perimeter());
	     
	     System.out.println("triangle =");
	     System.out.println(ob3.area());
	     System.out.println(ob3.perimeter());
		 
	 }
	 }


