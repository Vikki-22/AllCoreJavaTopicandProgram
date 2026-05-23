package Abstraction;

public class Rectangle extends Shape
{
  public double length, breadth;
  
  public void area() 
  {
	  System.out.println(" Area of Rectangle :" + length * breadth);
  }
  
  public Rectangle() {
	  
  }
  
  
  public Rectangle(double length, double breadth) {
	super();
	this.length = length;
	this.breadth = breadth;
}

  public double getLength() {
	return length;
  }

  public void setLength(double length) {
	this.length = length;
  }

  public double getBreadth() {
	return breadth;
  }

  public void setBreadth(double breadth) {
	this.breadth = breadth;
  }
  
}
