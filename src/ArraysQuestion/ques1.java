package ArraysQuestion;

public class ques1 {
	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		
		int sum=0,product=1;
		int count=0;
		for (int i=0;i<=arr.length-1;i++) {
			sum=sum+arr[i];
			product=product*arr[i];
			count++;
			
		}
		System.out.println("Array Question no 1:");
		
		System.out.println("Sum :"+sum);
		System.out.println("Count :"+count);
		System.out.println("Product :"+product);
		
		
	}

}
