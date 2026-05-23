package inheritance;

public class TextInh 
{
 public static void main(String[] args) {
//   circle obj create
		
	circle c=new circle();
	c.setColor("red");
	c.setBorderwidth(5);
	c.setRadius(5);
	  
//	circle details print
	
	System.out.println("    Circle Details    ");
	System.out.println(" color "+c.getColor()  +"  borderWidth "+c.Borderwidth);
	c.area();
	
	
System.out.println();
System.out.println("--------------------------------------------");

//rectangle obj create

rectangle r=new rectangle();
r.setColor("black");
r.setBorderwidth(5);
r.setBreadth(20);
r.setLength(10);
 
//rectangle details print

System.out.println("    Rectangle Details    ");
System.out.println(" color "+r.getColor()  +"  borderWidth "+r.Borderwidth);
r.area();
	
System.out.println();
System.out.println("--------------------------------------------");

//triangle obj create

Triangle t=new Triangle();
t.setColor("yellowe");
t.setBorderwidth(10);
t.setBase(4);
t.setLength(2);
 
//circle details print

System.out.println("    Triangle Details    ");
System.out.println(" color "+t.getColor()  +"  borderWidth "+t.Borderwidth);
t.area();
	
	
}
}
