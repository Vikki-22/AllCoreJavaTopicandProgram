package ColloectionQuestion;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class ques9 {
	public static void main(String[] args) {
		
		Map<Integer, Integer>  m= new LinkedHashMap<Integer, Integer>();
		m.put(1, 10);
		m.put(5, 20);
		m.put(4, 30);
		m.put(3, 50);
		m.put(2, 10);
		m.put(8, 20);
		m.put(9, 10);
		m.put(7, 20);
		m.put(6, 20);
		System.out.println(m);
		
		 Map<Integer, Integer> sortedmap= new TreeMap<Integer, Integer>(m);
		 for(Map.Entry<Integer, Integer> entry : sortedmap.entrySet()){
	            System.out.println(entry.getKey() + " " + entry.getValue());
		 }
		 System.out.println(sortedmap);
		 
		
	}

}
