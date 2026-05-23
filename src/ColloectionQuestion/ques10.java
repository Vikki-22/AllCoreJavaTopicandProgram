package ColloectionQuestion;

import java.awt.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class ques10 {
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
		
		
		 // Step 1: Convert to List
        java.util.List<Map.Entry<Integer, Integer>> list = new ArrayList<>(m.entrySet());

        // Step 2: Sort by value
        Collections.sort(list, (a, b) -> b.getValue() - a.getValue());

        // Step 3: Store in LinkedHashMap (to maintain order)
        Map<Integer, Integer> sortedMap = new LinkedHashMap<>();
        for (Map.Entry<Integer, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        System.out.println(sortedMap);
		
		
	}

}
