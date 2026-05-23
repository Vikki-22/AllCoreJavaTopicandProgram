package ColloectionQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class ques7b {
	public static void main(String[] args) {
		HashSet<Integer> n1=new HashSet<Integer>(Arrays.asList(10,20,30,4,5,60,70,40,50));
		System.out.println(n1);
	    ArrayList<Integer> n2= new ArrayList<Integer>(n1);
	    System.out.println(n1);
	}

}
