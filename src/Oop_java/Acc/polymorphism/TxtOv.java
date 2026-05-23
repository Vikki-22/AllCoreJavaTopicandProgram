package Oop_java.Acc.polymorphism;




public class TxtOv 
{
	
//third way using return type
	
public static Shape getShape(int i) 
{   
	if(i==1)
	{
		return new Cirlce(5);
		
	}
	if(i==2)
	{
		return new Rectangle(10, 20);
		
	}
	if(i==3)
	{
		return new  Triangle(5.2, 10.21);
		
	}
	return null;
}
	
	
//	   second way using method argument 
	   public static  double totalAreas(Shape x[]) {
		   double ar=0;
		    for( Shape a: x) 
		    {
		    	ar+=a.area();
		    }
		    return ar;
		   
	   }
	  
	  
   public static void main(String[] args) 
{
	

	   
// first way (using Array);
	   Shape sp[]= new Shape[3];
	   sp[0]= new Cirlce(2.5);
	   sp[1] = new Rectangle(10,20);
	   sp[2] = new Triangle(10,20);
	   
	   System.out.println("  first type using array");
	   
	   System.out.println( "  Circle    area ="+sp[0].area());
	   System.out.println( "  Rectangle area ="+sp[1].area());
	   System.out.println( "  Triangle  area ="+sp[2].area());
	   
    System.out.println(" ------------------------------");
    System.out.println();
    System.out.println(" second way using method argument");
    System.out.println(" total areas =" + totalAreas(sp) );
	   
	   
 System.out.println(" ------------------------------");
 System.out.println();
 System.out.println(" third way using return type");
 System.out.println(" ---------------address print--------------");
 System.out.println(" area of circle       ="+getShape(1) );
 System.out.println(" area of rectangle    ="+getShape(2) );
 System.out.println(" area of triangle     ="+getShape(3) );  // print address
 
 
// print value
 System.out.println(" ---------------value print--------------");
 System.out.println(" area of circle       ="+getShape(1).area());
 System.out.println(" area of rectangle    ="+getShape(2).area());
 System.out.println(" area of triangle     ="+getShape(3).area()); 
 
}
}
