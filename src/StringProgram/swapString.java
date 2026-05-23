package StringProgram;

public class swapString {
	public void swap(String a, String b) {
		a=a+b;
		b=a.substring(0, a.length()-b.length());
		a = a.substring(b.length());
		System.out.println(a);
		System.out.println(b);
	}
	
	public static void main(String[] args) {
		swapString ob=new swapString();
		ob.swap("Good", "Morning..!");
	}

}
