package Oop_java.Acc;

public class Account 
{
	 private String ActNo;
 private String Actype;
 private Double balance;
 public String getActNo() {
	return ActNo;
 }
 public void setActNo(String actNo) {
	ActNo = actNo;
 }
 public String getActype() {
	return Actype;
 }
 public void setActype(String actype) {
	Actype = actype;
 }
 public Double getBalance() {
	return balance;
 }
 public void setBalance(Double balance) {
	this.balance = balance;
 }
 
 
// deposite 
 public void deposite(double bal) 
 {
	 double amount= getBalance();
	 setBalance(getBalance()+bal);
 }
 
//  withdrawn
 
 public void  withdrawn(double bal) 
 {  if(getBalance()>=bal)
 {
	 double amount= getBalance();
	 setBalance(getBalance()-bal);
 }
 else 
 {
	  System.out.println("insuffficient balance");
 }
 }
 
// fundTransfer
 
 public void fundtransfer( Account xy , double amount) 
 {
	 double selfbalance=getBalance();
	
	 double total=xy.getBalance();
	 if (selfbalance>=amount) 
	 {
		 xy.setBalance(total+amount);
		 setBalance(getBalance()-amount);
		 System.out.println(xy.getActNo() +" transiction successfully "+xy.getBalance() );
		 
	 }
	 else {
		 
		 System.out.println("Transiction failed , due to insufficiant balance");
	 }
 }
}
