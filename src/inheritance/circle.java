package inheritance;

public class circle extends shape
{
    public double radius;
    
  public void area() {
	  System.out.println(" Area of circle ="+( Math.PI *radius*radius));
  }
	public double getRadius() {
		return radius;
	}

	public void setRadius(int radius) {
		this.radius = radius;
	}
    
}
