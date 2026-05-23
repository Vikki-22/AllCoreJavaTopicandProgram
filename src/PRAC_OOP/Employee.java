
package PRAC_OOP;

public class Employee 
{
 public String name;
 public  String designation;
 public double salary;
 public Employee(String name, String designation, double salary) {
	super();
	this.name = name;
	this.designation = designation;
	this.salary = salary;
 }
 
 public  void updateSalary(int x) 
 {
	 this.salary=salary+x;
	 System.out.println("your salary was incremented");
 }
 
 public void displayInfo() 
 {
	System.out.println("Name= "+name +"  Designation="+designation +"  salary="+ salary); 
 }
 
 public static void main(String args[]) {
	 Employee ob= new Employee("Vikki Chandrwanshi", "HR", 250000);
	 ob.displayInfo();
	 ob.updateSalary(5000);
	 ob.displayInfo();
 }
}
