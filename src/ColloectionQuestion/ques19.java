package ColloectionQuestion;

import java.util.ArrayList;
import java.util.Arrays;

public class ques19 {
	public static void main(String[] args) {
		ArrayList<Integer> ls1=new ArrayList<Integer>(Arrays.asList(10,30,40,35,75,5,50,25,15));
		ArrayList<Integer> ls2=new ArrayList<Integer>(Arrays.asList(10,30,25,15));
		ArrayList<Integer> ls3=new ArrayList<Integer>();
		for(Integer a:ls1) {
			if(!ls2.contains(a)) {
				ls3.add(a);	
			}
			
		}
		System.out.println(ls3);
	}

}
