package inheritance;

public class Triangle extends shape
{
 public double base;
 public double length;
 
 public void area() {
	 System.out.println("Area of Triangle ="+( 0.5 * base * length));
 }
 
 public double getBase() {
	return base;
 }
 public void setBase(double base) {
	this.base = base;
 }
 public double getLength() {
	return length;
 }
 public void setLength(double length) {
	this.length = length;
 }
 
 
 
}
