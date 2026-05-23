package PRAC_OOP;

public class rect 
{
   public int l,b;

   public rect(int l, int b) {
	super();
	this.l = l;
	this.b = b;
   }
   
   public double area() 
   {
	   return l*b;
   }

   public double perimeter() 
   {
	   return 2*(l+b);
   }
   public static void main(String args[]) 
   {
	rect a= new rect(10, 5);
	System.out.println(a.area());
	System.out.println(a.perimeter());
   }
}
