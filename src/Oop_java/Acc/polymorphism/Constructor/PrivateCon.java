package Oop_java.Acc.polymorphism.Constructor;

public class PrivateCon 
{

//	Private constructor are not access outside the class
//	 its access only inside the class .
	
	private PrivateCon() {
		System.out.println("  hlw this is private constructor. it's only access in the inside the class not acees is outside the class.");
	}
//	if we try to access the private  constructor of outside the class then error occur in our runtime system
	public static void main(String[] args) {
		PrivateCon ob=new PrivateCon();
	}
}
