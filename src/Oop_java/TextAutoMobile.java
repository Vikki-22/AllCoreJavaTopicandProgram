package Oop_java;

public class TextAutoMobile
{
  public static void main(String[] args) 
{
AutoMobile	ab=new AutoMobile	();
ab.setColor("Kariya");
ab.setMake("hayehayeBhusa");
ab.changeGear(5);
ab.Accelerator(120);

System.out.println(" Car Details =");
System.out.println(" Car Name      :"+ab.getmake());
System.out.println(" Car Color     :"+ab.getColor());
System.out.println(" Car Speed     :"+ab.getSpeed());
System.out.println(" Car Gear      :"+ab.getNo_of_GEAR());
System.out.println();
ab.pressBreak(50);
ab.changeGear(3);System.out.println(" Car Details =");
System.out.println(" Car Name      :"+ab.getmake());
System.out.println(" Car Color     :"+ab.getColor());
System.out.println(" Car Speed     :"+ab.getSpeed());
System.out.println(" Car Gear      :"+ab.getNo_of_GEAR());

}
  
}
