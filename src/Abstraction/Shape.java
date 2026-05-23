package Abstraction;

public abstract  class Shape 
{
 public String color;

 public abstract void area();
 
 public String getColor() {
	return color;
 }

 public void setColor(String color) {
	this.color = color;
 }
 
}
