package StringProgram;

public class twelath {
	public void twice(String x) {
		
		String name=x;
		String a=" ";
		
		for(int i=0;i<name.length();i++) 
		{
			a+= ""+name.charAt(i)+name.charAt(i);
		}
		System.out.println(a);
	}
    public static void main(String[] args) {
		twelath ob=new twelath();
		ob.twice("welcome");
	}
}
