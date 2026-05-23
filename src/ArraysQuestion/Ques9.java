package ArraysQuestion;

import java.util.Arrays;

public class Ques9 {
	public static void main(String[] args) {
		int arr[]= {50,20,40,30,70,54,21,35,25,65};
		int temp=0;
		System.out.println("Orignal Array = "+Arrays.toString(arr));
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length-1;j++) {
				if(arr[j]<arr[j+1]) {
					temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("Sorted array : ");
		
		System.out.println(Arrays.toString(arr));
		
	}

}
