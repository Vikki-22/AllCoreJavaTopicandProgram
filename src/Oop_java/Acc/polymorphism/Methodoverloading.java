package Oop_java.Acc.polymorphism;

public class Methodoverloading 
{
  public void add() {
	  int a,b,c;
	  a=25;
	  b=35;
	  c=a+b;
	  System.out.println(" Addtion 2 Arg default int :"+c);
  }
  
  public void add(int a ,int b) {
	  
	 int  c=a+b;
	  System.out.println(" Addtion 2 Arg int         :"+c);
  }
 
  public void add(int a ,int b,int x) {
	  
	 int  c=a+b+x;
	  System.out.println(" Addtion 3 Arg int         :"+c);
  }
  
  public void add(double a, double b) {
	  
	 double  c=a+b;
	  System.out.println(" Addtion 2 Arg double      :"+c);
  }
  
  public void add(double a, double b,double x) {
	  
	 double  c=a+b+x;
	  System.out.println(" Addtion 3 Arg double      :"+c);
  }
  
  public void add(String name, int age , String add) {
	  
	 
	  System.out.println(" String 3 Arg Details      :");
	  System.out.println("  Name    :"+name);
	  System.out.println("  Age     :"+age);
	  System.out.println("  Address :"+add);
  }
}
