package Abstraction;

public class Triangle extends Shape
{
  public double base, hieght;

  public void area() {
	  System.out.println("Area of Triangle  :"+ 0.5 *base * hieght);
  }
   public Triangle() {}
   
  public Triangle(double base, double hieght) {
	super();
	this.base = base;
	this.hieght = hieght;
}
  public double getBase() {
	return base;
  }

  public void setBase(double base) {
	this.base = base;
  }

  public double getHieght() {
	return hieght;
  }

  public void setHieght(double hieght) {
	this.hieght = hieght;
  }
  
}
