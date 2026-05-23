package ColloectionQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class ques7a {
	public static void main(String[] args) {
		ArrayList<Integer> ls1=new ArrayList<Integer>(Arrays.asList(10,20,10,20,30,40,50,30,40,50,6,0,70));
		
		HashSet<Integer> on=new HashSet<Integer>(ls1);
		
		System.out.println(ls1);
		System.out.println(on);
		
	}

}
