package inheritance.copy;

public class singleB  extends singleA
{
	
	  public String add;
	  public String getAdd() {
		  return add;
	  }
	  public void setAdd(String add) {
		  this.add = add;
	  }
	  
	  public void show() 
	  {
		  System.out.println("Details :-");
		  System.out.println();
		  System.out.println("  Name    :"+name);
		  System.out.println("  Age     :"+age);
		  System.out.println("  Address :"+add);
	  }
}
