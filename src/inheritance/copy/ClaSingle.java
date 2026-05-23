package inheritance.copy;

class Aa{
	public void show() {
		System.out.println("Yeah pranchal the great hai");
	}
}
  class Bb extends Aa{
	  public void show() {
		  super.show();  
//		  System.out.println("Or jo pranchal great hai vo chuthiya hai");
	  }
  }



public class ClaSingle 
{
 public static void main(String[] args) {
	 Bb ob= new Bb();
	 ob.show();
	
}
}
