package ColloectionQuestion;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class ques21 {
	public static void main(String[] args) {
		ArrayList<Integer> ls=new ArrayList<Integer>(Arrays.asList(10,20,30,50,40,50,10,80));
		HashMap<Integer, Integer> m=new HashMap<Integer, Integer>();
		
		for (Integer num : ls) {
            // If the map already contains the number, increment its count
            // Otherwise, put the number in the map with a count of 1
            m.put(num, m.getOrDefault(num, 0) + 1);
        }
		System.out.println(m);
	}

}
