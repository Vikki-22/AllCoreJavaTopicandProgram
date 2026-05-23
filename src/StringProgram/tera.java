package StringProgram;

public class tera {
	
	public void add(String a,String b,String c) {
		int x=Integer.parseInt(a);
		int y=Integer.parseInt(b);
		int z=Integer.parseInt(c);
		int add=x+y+z;
		System.out.println(add);
		
	}
	public static void main(String[] args) {
		tera ob= new tera();
		ob.add("50", "100", "150");
	}

}
