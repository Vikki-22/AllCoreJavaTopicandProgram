package Oop_java.Acc.polymorphism.Constructor;

public class Account 
{

public int ab() {
	return 5;
}
}
class SavingAccounnt extends Account
{
	public int ab() {
		return super.ab()+10;
	}
}
