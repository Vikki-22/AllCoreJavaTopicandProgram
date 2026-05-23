  package ArraysQuestion;

import java.util.Arrays;

public class Ques13 {
	public static void main(String[] args) {
		int arr1[]= {10,20,30,50,55};
		int arr2[]= {65,85,54,74,98,78};
		int arr3[]=new int[arr1.length+arr2.length];
		
		    int i=0;
			for(int a=0;a<arr1.length;a++) {
				arr3[i]=arr1[a];
				i++;
			}
			for(int a=0;a<arr2.length;a++) {
				arr3[i]=arr2[a];
				i++;
			}
			System.out.println(Arrays.toString(arr1));
			System.out.println(Arrays.toString(arr2  ));
			System.out.println(Arrays.toString(arr3));
		
	}

}
