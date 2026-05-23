package Oop_java.Acc.polymorphism.Constructor;

public class Per 
{
 public void changadd() {
	 System.out.println("person change the address");
 }
}
class emp extends Per
{
	 public void changadd() {
		 super.changadd();
		 System.out.println("employee change the address");
	 }
}
