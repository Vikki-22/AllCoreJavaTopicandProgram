package Oop_java.Acc.polymorphism.Constructor;

public class ConOverload 
{
  
	
	ConOverload(int a , int b)
	{
		int c=a+b;
		System.out.println(" int c= "+c);
		
	}
	
	ConOverload(double a , int b)
	{
		double c=a+b;
		System.out.println(" double c= "+c);
		
	}
	
	ConOverload(String name)
	{
		
		System.out.println(" Name = "+name);
		
	}
	
	ConOverload()
	{
		System.out.println("  The end");
		
	}
	
	public static void main(String[] args) 
	{
		
		ConOverload ob1=new ConOverload("Vikki Babu");
		ConOverload ob2=new ConOverload(10,20);
		ConOverload oob3=new ConOverload(20.5, 50);
		ConOverload ob=new ConOverload();
	}
}
