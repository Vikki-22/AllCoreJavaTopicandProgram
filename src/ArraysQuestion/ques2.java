package ArraysQuestion;

import java.util.Arrays;

public class ques2 {
	public static void main(String[] args) {
		int arr[]= {10,20,30,40,50,60,70};
		
		int temp;
		int left=0;
		int right=arr.length-1;
		System.out.println("Simple array:" );
		System.out.println(Arrays.toString(arr));
		System.out.println("-----------------After Reverse-----------------");
		while(left<right) {
			temp=arr[left];
			arr[left]=arr[right];
			arr[right]=temp;
			left++;
			right--;
			
		}
		System.out.println("Reverse array:" );
		System.out.println(Arrays.toString(arr));
	}

}
