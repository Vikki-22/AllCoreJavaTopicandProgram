package Oop_java;

public class Car {
	private String Color;
	private int Gear;
	private int Speed;
	
//	Color Set And Get Method 
	
	public void setColor( String cl) 
	{
	  Color=cl;	
	}
    
	public String getColor()
	{
	 return Color;	
	}
	
//	Gear Set and Get Method
	
	public void setGear(int g) {
		Gear=g;
		
	}
	
	public int getyGear() {
		return Gear;
	}
	
//	Set Speed And Get Speed of A Car
	
	public void Accelerator ( int sp) 
	{
	  Speed+=sp;
	}
    
	public void pushBreak( int b)
	{
		  Speed-=b;
	}
	 
	public int getSpeed() {
		return Speed;
	}
	
}
