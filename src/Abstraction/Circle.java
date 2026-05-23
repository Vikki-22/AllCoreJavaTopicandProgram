package Abstraction;

public class Circle extends Shape{

	public double radius;
	
	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}
      public Circle() {
    	  
      }
      
      
	public Circle(double radius) {
		super();
		this.radius = radius;
	}

	@Override
	public void area() {
		System.out.println(" Circle Area :"+ Math.PI *radius *radius);
		
	}
	

}
