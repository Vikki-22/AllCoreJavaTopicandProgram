
package StringProgram;

public class NoPositiveNegative {
	public void check(String ag) 
	{
		int a=Integer.parseInt(ag);
		boolean x=false;
		if (a<0) {
			System.out.println(x);
		} else {
              x=true;
              System.out.println(x);
		}
		
	}
	public static void main(String[] args) {
		NoPositiveNegative ob=new NoPositiveNegative();
		ob.check("-656");
		ob.check("1555");
	}

}
