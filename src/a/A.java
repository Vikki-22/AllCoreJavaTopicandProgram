package a;

public class A 
{
// Access Specifier
	 int p=10;
	 public int q=20;
	 protected int r=30;
	 private int s=40;
	 public static void main(String[] args) 
	 {
		 A obj=new A();
		System.out.println(" Default    :"+obj.p);
		System.out.println(" Public     :"+obj.q);
		System.out.println(" Protected  :"+obj.r);
		System.out.println(" Private    :"+obj.s);
	}
}
