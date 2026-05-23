package Oop_java;

public class AccountText
{
public static void main(String[] args) 
{
	Account ac=new Account();
	ac.setAccNumber("6548457828");
	ac.setAccountType("Employee_Account");
	ac.deposit(654200.0);
	ac.fundtransfer(100210.);
	
	System.out.println("Employee Details =>");
	System.out.println(" Account Number ="+ac.getAccNumber() +"   AccountType = "+ ac.getAccNumber() +"   Balance ="+ac.getBalance());
	ac.deposit(5464.20);
	ac.paybill(45421.);
	ac.fundtransfer(32100);
	System.out.println(" Account Number ="+ac.getAccNumber() +"   AccountType = "+ ac.getAccNumber() +"   Balance ="+ac.getBalance());
	ac.deposit(14245.00);
	ac.fundtransfer(545214);
	ac.withdrawal(5462211);
	ac.paybill(21352123);
	System.out.println(" Account Number ="+ac.getAccNumber() +"   AccountType = "+ ac.getAccNumber() +"   Balance ="+ac.getBalance());
}
}
