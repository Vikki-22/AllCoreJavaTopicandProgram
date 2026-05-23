package ColloectionQuestion;

import java.util.ArrayList;
import java.util.Collections;

public class ques4 {
	public static void main(String[] args) {
		ArrayList<Integer> ls=new ArrayList<Integer>();
		ls.add(20);
		ls.add(10);
		ls.add(50);
		ls.add(30);
		ls.add(15);
		ls.add(25);
		ls.add(55);
		ls.add(5);
		System.out.println(ls);
		
		Collections.sort(ls);
		System.out.println(ls);
		int secondHighest= ls.get(ls.size()-2);
		System.out.println("SecondHighest no :"+secondHighest);
	}

}
