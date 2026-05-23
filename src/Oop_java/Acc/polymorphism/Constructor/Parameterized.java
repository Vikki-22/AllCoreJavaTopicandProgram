package Oop_java.Acc.polymorphism.Constructor;

public class Parameterized 
{
	String name;
	int age;
   Parameterized(String name , int age)
   {
	this.name=name;
	this.age=age;
	
   }
     public void run()
     {   System.out.println();
    	 System.out.println("------------This is example of Perameterized Constructor-----------");
    	 
    	 System.out.println();
    	 System.out.println("  Name  = "+name);
    	 System.out.println("  Age   = "+age+" Year's OLD");
     }
     
     public static void main(String[] args) {
		Parameterized obj= new Parameterized("Vikki Chandrawanshi", 21);
		obj.run();
	}
}
