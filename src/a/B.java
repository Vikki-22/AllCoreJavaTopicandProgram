package a;

public class B  
{ 
	public static void main(String[] args) {
		
	
	 A obj=new A();
		System.out.println(" Default    :"+obj.p);
		System.out.println(" Public     :"+obj.q);
		System.out.println(" Protected  :"+obj.r);
//		System.out.println(" Private    :"+obj.s);
//		System.out.println(" Private    :"+obj.s);     Because private can not be access into the other class
}
}