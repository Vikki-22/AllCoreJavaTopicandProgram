package PRAC_OOP;

import java.util.ArrayList;

class banking{
	int AccNo;
	String  AccName;
	double balance;
	public banking(int accNo, String accName, double balance) {
		super();
		this.AccNo = accNo;
		this.AccName = accName;
		this.balance = balance;
	}
	void deposite(double salary) {
		if(salary<0) {
			System.out.println("Enter the positive value---");
		} 
		else {
			balance+=salary;
			System.out.println("Succesfully Deposite..!"+salary);
		}
		
	}
	
	void withdraw(double salary) {
		if(salary>balance){
			System.out.println("insufficiant balance in your Account");
		} 
		else {
			balance-=salary;
			System.out.println("Succesfully Withdraw..!"+salary);
			
		}
		
	}
	 public String toString() {
	        return "AccNo: " + AccNo+ ", AccName: " + AccName + ", Balance: " + balance;
	        
	    }
}
public class Bank {
	public static void main(String[] args) {
		ArrayList<banking> ls=new ArrayList<banking>();
		ls.add(new banking(101, "Vikki", 50000));
		ls.add(new banking(102, "Ankit", 65000));
		for(banking s:ls) {
			System.out.println(s);
		}
		ls.get(0).deposite(500);
	
		ls.get(1).withdraw(2500);
		for(banking s:ls) {
			System.out.println(s);
		}
		
	}

}
