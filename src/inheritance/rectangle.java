package inheritance;

public class rectangle extends shape
{
   public double length;
   public double breadth;
   
   public void area () {
	   System.out.println(" Area of circle ="+  (length*breadth));
   }
   public double getLength() {
	return length;
   }
   public void setLength(int length) {
	this.length = length;
   }
   public double getBreadth() {
	return breadth;
   }
   public void setBreadth(int breadth) {
	this.breadth = breadth;
   }
   
}
