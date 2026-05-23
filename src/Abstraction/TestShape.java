package Abstraction;

public class TestShape 
{
 public static void main(String[] args) 
{
  Shape sc= new Circle(5);
  Shape sr = new Rectangle(2.5, 10);
  Shape st = new Triangle(2.6, 12);
  sc.area();
  sr.area();
  st.area();
//  System.out.println(" area :"+sc.area());
}
}
