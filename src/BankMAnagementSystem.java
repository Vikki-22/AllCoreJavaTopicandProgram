import java.util.Scanner;

class BankAccount
{
   String Name;
   int AccNO;
   double balance;
   
   public BankAccount(String name, int accNO, double balance) {
	super();
	this.Name = name;
	this.AccNO = accNO;
	this.balance = balance;
   }
   
   public void deposite(double money) 
   {
	   System.out.println("Amount Deposite: " +money);
	   balance+= money;
	   System.out.println("your money has been successfully deposite on your current account");
      
   }
   
   public void withdraw(double pese) 
   {
	   if(pese<balance) 
	   { 
		    System.out.println("Amount Withdrawn: " + pese);
		    balance-=pese;
		    System.out.println("your money has been successfully withdraw om your account");
		    
	   }
	   else 
	   {
		  System.out.println("Insufficient Balance! in your account pls check your account balance and try again withdraw procss ! Thank You"); 
	   }  
 
   }
   
	public void display() 
	{
	       System.out.println(" Name ="+ Name);
	       System.out.println(" AccountNUmber ="+ AccNO);
	       System.out.println(" Balance ="+ balance);
	}  
	
   }

public class BankMAnagementSystem
{
 public static void main(String args[])
 {
	 System.out.println(" Enter your name");
	 Scanner sc=new Scanner(System.in);
	 String Name= sc.nextLine();
	
	 System.out.println(" Enter your Accno");
	 int accno= sc.nextInt();
	 
	 System.out.println(" Enter your balance");
     double balance= sc.nextDouble();
     
     BankAccount ob1=new BankAccount(Name, accno, balance);
      
     int choice;
     
     do {
         System.out.println("\n1.(1)Deposit\n2. (2)Withdraw\n3. (3)Display\n4. (4)Exit");
         System.out.print("Enter choice: ");
         choice = sc.nextInt();
         switch(choice)
         {
         case 1:
             System.out.println("Enter amount: ");
             ob1.deposite(sc.nextDouble());
             break;
         case 2:
             System.out.println("Enter amount: ");
             ob1.withdraw(sc.nextDouble());
             break;
         case 3:
             ob1.display();
             break;
         }         
         

     }while(choice != 4);
	 
 }
}
