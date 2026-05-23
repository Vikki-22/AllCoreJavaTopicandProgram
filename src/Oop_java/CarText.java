package Oop_java;

public class CarText 
{
  public static void main(String[] args)
 {
  Car c=new Car();	
  c.setColor("Black");
  c.setGear(4);
  c.Accelerator(20);
  c.Accelerator(50);
  System.out.println("Car Details =");
  System.out.println( "Color ="+c.getColor() +"   Gear =" +c.getyGear() +"   Speed =" +c.getSpeed());
  
  System.out.println();
  System.out.println();
  
  System.out.println(" After press break and Change the Gear");
  System.out.println();
  c.setColor("Black");
  c.setGear(3);
  c.pushBreak(20);
  System.out.println( "Color ="+c.getColor() +"   Gear =" +c.getyGear() +"   Speed =" +c.getSpeed());
  
}
}
