package ArraysQuestion;

import java.util.Arrays;

public class Ques5 {
	
		public static void main(String[] args) {
			int arr[]= {10,20,30,10,30,40,50,20};
		
			
			for(int i=0;i<arr.length;i++) {
				
				boolean duplicate=false;
				
				for(int j=0;j<i;j++) {
					if(arr[i]==arr[j]) {
						duplicate=true;
					}
				}
				if(duplicate) {
					System.out.println( "uniqe value "+arr[i]);
				}
				
			}
			
			

		}
	}


