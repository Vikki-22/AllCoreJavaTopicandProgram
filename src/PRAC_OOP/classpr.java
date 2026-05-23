package PRAC_OOP;

 class stu
{
  public String name;
  public int age;
   
  public void desplay()
  {
	  System.out.println(name +"  "+age);
  }
 
}
 public class classpr
 {
	public static void main(String []args)
	{
	stu s1 = new stu();	
	s1.name="vikki";
	s1.age =25;
	s1.desplay();
	}
 }
 