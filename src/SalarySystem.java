import java.util.Scanner;

class employee{
	 
	String name;
	double basic ,hra, GrossSalary,da; 
	
	void input() {
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter the employee name =");
		name=sc.nextLine();
		System.out.print("Enter the employee basic salary =");
		basic=sc.nextDouble();
	}
	
	void CalculateSalary()
	{
		hra=0.2*basic;
		da=0.1*basic;
		GrossSalary=hra+da+basic;
	}
	
	void displaySalry()
    {
	System.out.println("Employee Name "+name);	
	System.out.println("Basic Salary "+basic);	
	System.out.println("HRA "+hra);	
	System.out.println("Da "+da);	
	System.out.println("Gross Salary "+GrossSalary);	
	
    }
	}





public class SalarySystem {

	public static void main(String args[]) 
	{
		employee ob=new employee();
		ob.input();
		ob.CalculateSalary();
		ob.displaySalry();
	}
}
