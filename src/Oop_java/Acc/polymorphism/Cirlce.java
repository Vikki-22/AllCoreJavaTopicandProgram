package Oop_java.Acc.polymorphism;

public class Cirlce extends Shape
{

public double radius;

public double getRadius() {
	return radius;
}

public void setRadius(double radius) {
	this.radius = radius;
}



public Cirlce(double radius) {
	
	this.radius = radius;
}

@Override
public double area() {
	// TODO Auto-generated method stub
	return Math.PI*radius*radius;


}



}