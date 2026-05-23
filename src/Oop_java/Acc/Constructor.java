package Oop_java.Acc;

public class Constructor 

{ String name;
  int age;
  String add;
  String mo;
     public Constructor() {
		System.out.println(" this is default constructor");
	}
      public Constructor(String name, int age)
     {
    	this.name=name;  
    	 this.age=age;
    	 System.out.println("2 perameterized  Constructor");
    	 
     }
      
      public Constructor(  String name, int age,String add,String mo)
      {
//    	 this.Constructor();
     	this.name=name;  
     	 this.age=age;
     	 this.add=add;
     	 this.mo=mo;
     	 System.out.println(" this is 4 perameterized constructor"); 
     	 
      }
      
  
}
