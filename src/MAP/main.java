package MAP;

import java.util.HashMap;
import java.util.Map;

public class main {
	
	public static void main(String[] args) {
		Map<Integer, EMPprac> m= new HashMap<Integer, EMPprac>();
		m.put(1, new EMPprac("Vikki", "CSE", 20));
		m.put(4, new EMPprac("MAHIMA", "MECH", 21));
		m.put(2, new EMPprac("Khushal", "CSE", 22));
		m.put(1, new EMPprac("Kavita", "CIVIL", 19));
		
		System.out.println(m);
		
	}

}

