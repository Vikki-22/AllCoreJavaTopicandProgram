package PRAC_OOP;

public class Person
{
 public String name;
 public int age;
 public Person(String name, int age) {
	super();
	this.name = name;
	this.age = age;
 }

 public void display() 
 {
	 System.out.println("name = "+name  +"   age = " +age);
 }
public static void main(String args[])
{
   Person obj= new Person("Vikki", 21);
   Person obj1=new Person("Saurabh",20);
   obj.display();
   obj1.display();
}
 
}
