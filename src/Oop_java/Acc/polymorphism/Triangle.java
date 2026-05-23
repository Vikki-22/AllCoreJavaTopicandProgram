package Oop_java.Acc.polymorphism;

class Triangle extends Shape
{
	public double base,hieght;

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
	public Triangle() {
		
	}

	public Triangle(double base, double hieght) {

		this.base = base;
		this.hieght = hieght;
	}

	@Override
	public double area() {
		// TODO Auto-generated method stub
		return 0.5*base*hieght;
	}
	
	
}