package Oop_java.Acc;

public class AccText 
{
  public static void main(String[] args) {
	 Account vikki=new Account();
	 Account pranchaL=new Account();
	 vikki.setActNo("101"); 
	 vikki.setActype("Current");
	 vikki.setBalance(5000.0);
	 pranchaL.setActNo("202"); 
	 pranchaL.setActype("Saving");
	 pranchaL.setBalance(3000.0);
	 System.out.println(" VIkki Details :-");
	 System.out.println(vikki.getActNo() +"  "+vikki.getActype() +"  " +vikki.getBalance());
	 System.out.println();
	 System.out.println(" Pranchal Details :-");
	 System.out.println(pranchaL.getActNo() +"  "+pranchaL.getActype() +"  " +pranchaL.getBalance());
	 System.out.println(" deposite ");
	  vikki.deposite(2000);
	  System.out.println(vikki.getBalance());
	  System.out.println("withdrawn");
	  pranchaL.withdrawn(4000);
	  System.out.println(pranchaL.getBalance());
	  vikki.fundtransfer(pranchaL,4000);
	  System.out.println();
	  System.out.println();
	  System.out.println(" VIkki Details :-");
		 System.out.println(vikki.getActNo() +"  "+vikki.getActype() +"  " +vikki.getBalance());
		 System.out.println();
		 System.out.println(" Pranchal Details :-");
		 System.out.println(pranchaL.getActNo() +"  "+pranchaL.getActype() +"  " +pranchaL.getBalance());
	  
	  
}
}
