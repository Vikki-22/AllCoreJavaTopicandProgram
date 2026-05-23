package Oop_java;

import java.util.Date;

public class Person2 
{
      private String Name;
      private Date DOB;
      private Add Address;
      public static final int AVG_AGE=70;
      
      
      public String getName() {
		return Name;
	}
	  public void setName(String name) {
		  Name = name;
	  }
	  public Date getDOB() {
		  
		   return DOB;
	  }
	  public void setDOB(Date dOB) {
		  this.DOB= dOB;
	  }
	 
	  
	  public int getAge()
	  {
		  return AVG_AGE;
	  }
      
	
}
