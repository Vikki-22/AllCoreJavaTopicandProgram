package a;

public class C extends A
{
	public static void main(String[] args) {
		
		
		 C obj=new C();
			System.out.println(" Default    :"+obj.p);
			System.out.println(" Public     :"+obj.q);
			System.out.println(" Protected  :"+obj.r);
//			System.out.println(" Private    :"+obj.s);     Because private can not be access into the other class
	}
}
