package b;
import a.A;

public class E extends A
{
	
		public static void main(String[] args) {
			
			
			 E obj=new E();
//				System.out.println(" Default    :"+obj.p);     Default Private  can not be access into the other package extends( cant't inherit) class
				System.out.println(" Public     :"+obj.q);
				System.out.println(" Protected  :"+obj.r);
//				System.out.println(" Private    :"+obj.s);     Because Private  can not be access into the other package extends( cant't inherit) class
		}
}
       