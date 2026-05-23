package Oop_java;

public class lpersonText 
{
     public static void main(String[] args) 
    {
	     Person v=new Person();
	     Person m=new Person();
	     
	     v.Setname("Vikki Chandrawanshi");
	     m.Setname("Mahima Chandrawanshi");
	     v.Setage(21);
	     m.Setage(21);
	     v.SetAdd("Aamgaon Seoni MP 480661");
	     m.SetAdd("Katangi Seoni MP 480661");
	     System.out.println(" Vikki Details :- ");
	     System.out.println("Name    :"+v.getname());
	     System.out.println("Age     :"+v.getage());
	     System.out.println("Address :"+v.getAdd());
	     System.out.println();
	     System.out.println(" Mahii Details :- ");
	     System.out.println("Name    :"+m.getname());
	     System.out.println("Age     :"+m.getage());
	     System.out.println("Address :"+m.getAdd());
	     System.out.println();
	}
}
