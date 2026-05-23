package PRAC_OOP;

abstract class shape 
{
      abstract double area();
      abstract double perimeter();
     
}
 class rectangle extends shape{
	 
public int l;
public int b;

	public rectangle(int l, int b) {
	super();
	this.l = l;
	this.b = b;
}

	@Override
	double area() {
		return l*b;
		
	}

	@Override
	double perimeter() {
		// TODO Auto-generated method stub
		return 2*(l+b);
	}
	 
 }
	 
 
 
 class circle extends shape{

	 
	 double r;
	 double pi=3.14;
	 
	public circle(double r) {
		super();
		this.r = r;
		
	}

	@Override
	double area() {
		// TODO Auto-generated method stub
		return pi*r*r;
	}

	@Override
	double perimeter() {
		// TODO Auto-generated method stub
		return 2*pi*r;
	}
	 
 }
 
 class triangle extends shape{
   double a,b,c;
   
	public triangle(double a, double b, double c) {
	super();
	this.a = a;
	this.b = b;
	this.c = c;
}

	@Override
	double area() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	double perimeter() {
		// TODO Auto-generated method stub
		return a+b+c;
	}
	 
	 
 }
