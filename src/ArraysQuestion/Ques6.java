package ArraysQuestion;

import java.util.Arrays;
import java.util.Scanner;

public class Ques6 {
	public static void main(String[] args) {
		int arr[]= new int[10];
		System.out.println("enter the value of arrays");
		Scanner sc=new Scanner(System.in);
		for(int a=0;a<arr.length;a++) {
			arr[a]=sc.nextInt();
		}
		
	    System.out.println(Arrays.toString(arr));
//	    maximum value find
//	    minimum value find
	    int max=arr[0];
	    int min=arr[0];
	    for(int j=1;j<arr.length;j++) {
	    	if(max<arr[j]) {
	    		max=arr[j];
	    	}
	    	if(min>arr[j]) {
	    		min=arr[j];
	    	}
	    }
		System.out.println("max elemnt :"+max);
		System.out.println("min elemnt :"+min);
	}

}
