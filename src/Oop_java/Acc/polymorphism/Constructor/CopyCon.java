package Oop_java.Acc.polymorphism.Constructor;

public class CopyCon 
{
    String name;
    int age;
    
    public CopyCon( String name, int age) {
		this.name=name;
		this.age=age;
	
	}

    CopyCon(CopyCon obj2 )
    {
    	this.name=obj2.name;
		this.age=obj2.age;
    }
    
 
    public static void main(String[] args) 
    {
		CopyCon obj1=new CopyCon("Vikki Chandrawanshi", 21);
    	System.out.println("-----This is first constructor------");
    	System.out.println( "    Name  : "+obj1.name);
    	System.out.println( "     Age  : "+obj1.age);
    	System.out.println();
		
		
		CopyCon obj2=new CopyCon(obj1);
		System.out.println("-----This is copy constructor------");
    	System.out.println( "    Name  : "+obj2.name);
    	System.out.println( "     Age  : "+obj2.age);
    	System.out.println();
	}

}
