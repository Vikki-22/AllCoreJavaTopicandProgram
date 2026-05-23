package Interface;

public interface Binter 
{
 public void show();
 public  default void text() //java 7 provide define the interface method inside the interface
 {
	System.out.println("Example of java 7 define method inside the interface--Binterface"); 
 }
 
}
