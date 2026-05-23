package inheritance.copy;

public class TextSingle 
{
   public static void main(String[] args) {
	
	   singleB ob=new singleB();
	    ob.setName("Vikki Chandrawanshi  "
	    		+ "");
	    ob.setAge(21);
	    ob.setAdd(" aamgaon" );
	    System.out.println(" first class getter methods");
	    System.out.println(ob.getName()   + ob.getAge()  + ob.getAdd());
	    System.out.println();
	    System.out.println(" second class access ");
	    System.out.println();
	    ob.show();
}
 
   
}
