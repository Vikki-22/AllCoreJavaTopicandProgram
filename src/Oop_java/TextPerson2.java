package Oop_java;

import java.util.Date;

public class TextPerson2 
{
  public static void main(String[] args) 
 {
	 Person2 obj=new Person2();
	 Date dt=new Date();
	 Add ad=new Add();
	 ad.setVil("Amgaon");
	 ad.setCity("Seoni");
	 ad.setState("Madhya Pradesh");
//	 obj.setAddress(ad);
	 obj.setName("Vikki33333333333 Chandrawanshi");
	 dt.setDate(22);
	 dt.setMonth(4);
	 dt.setYear(104);
	 obj.setDOB(dt);
	 System.out.println(" Vikki details :-");
	 System.out.println();
	 System.out.println(" Name       :"+obj.getName());
	 System.out.println(" Age        :"+obj.getAge());
	
	 System.out.println(" DOB        :"+obj.getDOB());
//	 System.out.println(" Address    :"+obj.getAddress().getVil() +" "+obj.getAddress().getCity()+" "+obj.getAddress().getState());
 }
}
