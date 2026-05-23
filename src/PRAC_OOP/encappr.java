package PRAC_OOP;
class enc{
	private String name;
	
	public void setname(String name) {
	this.name=name;	
	}
	public String getname() {
		return name;
	}
	
}

public class encappr 
{
 public static void main(String args[])
 {
	 enc obj = new enc();
	 obj.setname("Vikki");
	 System.out.println(obj.getname());
 }
}
