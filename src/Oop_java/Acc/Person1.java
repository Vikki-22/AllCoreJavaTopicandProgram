package Oop_java.Acc;

public class Person1

{
    private String AcNumber;
    private String AccType;
    private  Double Balance;
	public String getAcNumber() {
		return AcNumber;
	}
	public void setAcNumber(String acNumber) {
		AcNumber = acNumber;
	}
	public String getAccType() {
		return AccType;
	}
	public void setAccType(String accType) {
		AccType = accType;
	}
	public Double getBalance() {
		return Balance;
	}
	public void Deposite(Double balance) {
		Balance += balance;
	}
	public void Withdrawal(Double balance) {
		Balance -= balance;
	}
	public void PayBill(Double balance) {
		Balance -= balance;
	}
    
}
