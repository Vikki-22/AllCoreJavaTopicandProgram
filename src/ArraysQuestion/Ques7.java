package ArraysQuestion;

public class Ques7 {
      public static void main(String[] args) {
		int ar[]= {10,0,30,51,45,65,68,25,71,55,35,40};
		for(int i=0;i<ar.length;i++) {
			 if(ar[i]%2==0) {
				 System.out.println("Even : "+ar[i]);
			 }
			 else {
				 System.out.println("Odd : "+ar[i]);
			 }
		}
	}
}
