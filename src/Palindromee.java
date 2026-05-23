import java.util.Scanner;

public class Palindromee {
	public static void main(String[] args) {
		System.out.println("enter your no to check no is palindorme or not :");
		Scanner sc= new Scanner(System.in);
		int a=sc.nextInt();
		
		
		String no=String.valueOf(a);
		
		String no2="";
		for(int i=no.length()-1;i>=0;i--) {
			
			no2+=no.charAt(i);
		}
		System.out.println(no2);
		if (no.equals(no2)) {
			System.out.println("no is palindrome");
		} else {
            System.out.println("no is not palindrome");
		}
		
	}

}
