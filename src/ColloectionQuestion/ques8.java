package ColloectionQuestion;

import java.util.ArrayList;
import java.util.Collections;

public class ques8 {
	
	public static void main(String[] args) {
		ArrayList<Students> ls=new ArrayList<Students>();
		
		ls.add(new Students("Vikki Chandrawanshi", 21, "B Tech", 06));
		ls.add(new Students("Keshav Sanodiya", 20, "AIML", 02));
		ls.add(new Students("Prince Gupta", 18, "B Tech", 05));
		ls.add(new Students("Saurabh Chandrawanshi", 22, "AIML", 07));
		ls.add(new Students("Nandu", 25, "B tech", 01));
		
		for(Students s:ls) {
			System.out.println(s);
			
		}
		Collections.sort(ls, new agecomprator());
		
		System.out.println("--------------------------------------------");
		System.out.println();
		System.out.println("Age Comparator");
		
		for(Students s:ls) {
			System.out.println(s);
			
		}
		System.out.println();
		System.out.println("--------------------------------------------");
		System.out.println();
		Collections.sort(ls, new rollnocomprator());
		
		for(Students s:ls) {
			System.out.println(s);
			
		}
		
	}

}
