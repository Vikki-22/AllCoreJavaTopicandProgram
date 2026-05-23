package ArraysQuestion;

public class Ques12 {
	public static void main(String[] args) {
		System.out.println("WAP to find second largest value of given array :0");
		int arr[]= {20,30,50,40,21,55};
		int largest=arr[0];
		int seclargest=arr[1];
		for(int j=1;j<arr.length;j++) {
			if(largest<arr[j]) {
				seclargest=largest;
    			largest=arr[j];
    			
    		}
	    	else if (arr[j]>seclargest &&arr[j]!=largest) {
	    		seclargest=arr[j];
				
			}
		}
		System.out.println("Largest"+largest +"   " +" Secolargest "+seclargest);
	}

}
