package Exception;

class InSufficiantBalance extends Exception{

	public InSufficiantBalance(String msg) {
		super(msg);
		// TODO Auto-generated constructor stub
	}
	
}
class bank{
	
	private double Balance;

	public bank(double balance) {
		super();
		Balance = balance;
	}
	
	public void withdraw(double money) throws InSufficiantBalance
	
	{
		if (money<0) {
			throw new  ArithmeticException("invalid choice");
		}
		if(money>Balance) {
			throw new InSufficiantBalance("bsdke account jitne pese nahi hai utne kyu nikal rhi hai gandu \n  jitne hai usme se nikal na lwde ");
		}
		else {
			System.out.println(" Succesfully "+money +"  Withdraw......");
			Balance-=money;
			System.out.println("Account Balance :"+Balance);
		}
		}
	}


public class Banking {
              public static void main(String[] args) {
				bank ob=new bank(55000);
				try {
				ob.withdraw(15000);
				}catch (Exception e) {
					System.out.println(e.getMessage());
				}
				
				try {
					ob.withdraw(100000);
					}catch (Exception e) {
						System.out.println(e.getMessage());
					}
				try {
					ob.withdraw(-5000);
					}catch (Exception e) {
						System.out.println("Envalid input");
					}
				
			}
}
