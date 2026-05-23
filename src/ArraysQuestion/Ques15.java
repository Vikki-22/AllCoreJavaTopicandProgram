package ArraysQuestion;

import java.util.Arrays;

public class Ques15 {
	  public static void main(String[] args) {
			int arr []= {10,20,30,40};
			System.out.println(Arrays.toString(arr));
			int temp=arr[arr.length-1];
			for(int i=arr.length-1;i>=0;i--) {

					if(i==0) {
						arr[0]=temp;
					}else {
						arr[i]=arr[i-1];
					}
			}

			System.out.println(Arrays.toString(arr));
			}

}
