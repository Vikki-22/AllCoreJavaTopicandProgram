package WrapperClass;

 class Simple <vikki>{
	 vikki data;
	 public Simple(vikki data) {
		this.data=data;
		 
	 }
	  public String toString() {
		  return "Simple [ data = "+ data +"]";
		  
	  }
	
public static void main(String args[])
{
	Simple <Float> sc = new Simple(15.25);
	System.out.println(sc);
	Simple <Integer> sb = new Simple(22);
	System.out.println(sb);
}
}
