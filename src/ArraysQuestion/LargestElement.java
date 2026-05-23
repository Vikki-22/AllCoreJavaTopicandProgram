package ArraysQuestion;

import java.util.Scanner;


public class LargestElement {
 public static void main(String[] args) {
	int[] arr=new int[10];
	
	System.out.println("Enter the valur of array :");
	Scanner sc= new Scanner(System.in);
	for(int i=0;i<arr.length;i++) {
		  arr[i]=sc.nextInt();
	}
	 
	System.out.println("large value");
	int l=arr[0];
	for(int k=1;k<arr.length;k++) {
		if(l<arr[k]) 
		{
			l=arr[k];
			
		}
		
	}
	System.out.println("max value :" +l);
	
}
}
