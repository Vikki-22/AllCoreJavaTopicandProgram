package Abstraction;

public class Simpletext extends SimpleAbs
{
	public void run() 
	{
		System.out.println(" Example of abstract method and class");
	}
	public static void main(String[] args)
	{
		SimpleAbs obj = new Simpletext() ;
		obj.run();
	}
}
