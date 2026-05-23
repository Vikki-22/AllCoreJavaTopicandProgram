package Oop_java.Acc;

public class star {
	
	public static void main(String[] args) 
	{
//		uper 
		for(int i=1;i<=5;i++) 
		{
			for(int k=i;k<=4;k++) 
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print(" *");
			}
			System.out.println();
		}
//		lower
		for(int i=1;i<=5;i++) 
		{
			for(int k=4;k<=i;k--) 
			{
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++)
			{
				System.out.print(" *");
			}
			System.out.println();
		}
	}
    
}
