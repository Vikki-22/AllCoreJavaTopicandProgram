package ArraysQuestion;

import java.util.Arrays;

import MAP.main;

public class Ques14 {
   public static void main(String[] args) {
	int arr []= {10,20,30,40};
	System.out.println(Arrays.toString(arr));
	int temp=arr[0];
	for(int i=0;i<arr.length-1;i++) {
			arr[i]=arr[i+1];
			if(arr.length-2==i) {
				arr[arr.length-1]=temp;
			}
	}

	System.out.println(Arrays.toString(arr));
	
}
}
