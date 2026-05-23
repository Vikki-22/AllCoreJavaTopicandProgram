import java.util.Scanner;

public class PrimeNot {
	public static void main(String[] args) {
		System.out.println("Enter the no");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		boolean no=true;
		for(int i=2;i<a/2;i++) {
			if(a%i==0) {
				no=false;
				break;
			}
			
		}
		if(no) {
			System.out.println("no is prime :");
		}
		else {
			System.out.println("no is not prime");
		}
	}
  
}
