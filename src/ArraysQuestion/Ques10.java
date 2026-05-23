package ArraysQuestion;

import java.util.Arrays;

public class Ques10 {
	public static void main(String[] args) {
		int arr[]= {10,25,20,30,40};
		int a2[]=new int[arr.length+1];
		for(int i=0;i<arr.length;i++) {
			a2[i]=arr[i];
		}
		a2[a2.length-1]=60;
//		for(int a :a2) {
//			System.out.println(a);
//		}
		System.out.println(Arrays.toString(a2));
	}

}
