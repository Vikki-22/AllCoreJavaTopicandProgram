package PRAC_OOP;

public class Dog 
{
   public String name ;
   public String bread;
   
//   constructor create for set value
   public Dog(String name, String bread) {
	super();
	this.name = name;
	this.bread = bread;
   }

// setter use for change the value of attribute
   public void setName(String bread) {

	this.bread = bread;
   }

public void display() {
	System.out.println("Name = "+ name  +"   Bread = "+bread);
}

public static void main (String args[]) {
	Dog s1=new Dog("Tommy", "Desi");
	Dog s2=new Dog("hira", "ViDesi");
	s1.display();
	s2.display();
	System.out.println(" after change the bread");
	s1.setName("Awara");
	s2.setName("German Shepard");
	s1.display();
	s2.display();
}

   
   
}
