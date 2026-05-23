package Oop_java.Acc.polymorphism.Constructor;

public class Person1 
{
private String name;
private int age ;
private String add;
public Person1()
{
	System.out.println("Default person");	
}
public Person1(String name, int age, String add) {
	super();
	this.name = name;
	this.age = age;
	this.add = add;
	System.out.println("4para Emp");
}

}
class Employee extends Person1
{
	private String Post;
	private double salary;
	
	Employee(){
		System.out.println("Default Emp");
		
	}

	public Employee(String name,int age,String add,String post, double salary) {
		super(name,age,add);
		this.Post = post;
		this.salary = salary;
		System.out.println("para 6 emp");
	}
	
}