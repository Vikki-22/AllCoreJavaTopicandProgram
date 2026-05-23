package Oop_java;

public class Account 
{
   private String accNumber;
   private String accountType;
   private double balance;
   public String getAccNumber() {
	return accNumber;
   }
   public void setAccNumber(String accNumber) {
	this.accNumber = accNumber;
   }
   public String getAccountType() {
	return accountType;
   }
   public void setAccountType(String accountType) {
	this.accountType = accountType;
   }
   public double getBalance() {
	return balance;
   }
   public void deposit(double balance) {
	this.balance += balance;
   }
   public void withdrawal(double balance) {
		this.balance -= balance;
		
	   }
   public void fundtransfer(double balance) {
		this.balance -= balance;
	   }
   public void paybill(double balance) {
		this.balance -= balance;
	   }
}
