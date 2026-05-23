package Oop_java.Acc.polymorphism.Constructor;

public class TextAccount 
{
public static void main(String[] args)
{
	Account ob1= new Account();
	Account ob2= new SavingAccounnt();
	SavingAccounnt ob3=new SavingAccounnt();
	System.out.println(ob1.ab());
	System.out.println(ob2.ab());
	System.out.println(ob3.ab());
}
}
