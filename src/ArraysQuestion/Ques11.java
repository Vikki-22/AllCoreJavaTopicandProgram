package ArraysQuestion;

import java.util.Arrays;
import java.util.Scanner;

public class Ques11 {
	public static void main(String[] args) {
		int arr[]= new int[6];
		System.out.println("enter the value of arrays");
		Scanner sc=new Scanner(System.in);
		for(int a=0;a<arr.length;a++) {
			arr[a]=sc.nextInt();
		}
		
	    System.out.println(Arrays.toString(arr));
//	    maximum value find
//	    minimum value find
	    int largest=arr[0];
	    int smallest=arr[0];
	    for(int j=1;j<arr.length;j++) {
	    	if(largest<arr[j]) {
	    		largest=arr[j];
	    	}
	    	if(smallest>arr[j]) {
	    		smallest=arr[j];
	    	}
	    }
		System.out.println("Largest elemnt :"+largest);
		System.out.println("Smallest elemnt :"+smallest);
	}


}
