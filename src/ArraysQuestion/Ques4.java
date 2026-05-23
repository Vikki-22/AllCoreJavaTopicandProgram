package ArraysQuestion;

public class Ques4 {
	public static void main(String[] args) {
		int arr[]= {10,20,30,10,30,40,50,20};
		
		int count=arr.length;
		int duplicate_count=0;
		
		for(int i=0; i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j])
				{
					duplicate_count++;
					break;
				}else {
					
				}
			}
//			System.out.println(" Total Element :"+count);
//			System.out.println("Duplicate Element :"+duplicate_count);
		}
		System.out.println(" Total Element :"+count);
		System.out.println("Duplicate Element :"+duplicate_count);
	}
}
