package Oop_java.Acc;

public class textCON {
	public static void main(String[] args) 
	{
	    Constructor ob=new Constructor();
	    System.out.println("---------------------------------");
	    Constructor ob2=new Constructor("Vikki Chandrawanshi", 20);
	    System.out.println("----------------------------------");
	    Constructor ob3=new Constructor("Vikki bhau", 20, "amgaon", "62637388708");
	   
	    System.out.println(  "     Name    :"+ob3.name);
	    System.out.println(  "     Age     :"+ob3.age);
	    System.out.println(  "     Address :"+ob3.add);
	    System.out.println(  "     Mo      :"+ob3.mo);
	    
	}
	

}
