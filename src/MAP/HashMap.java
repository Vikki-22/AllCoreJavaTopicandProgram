package MAP;

import java.util.Map;

public class HashMap {
	
	public static void main(String[] args) {
		Map<Integer, String> m= new java.util.HashMap<Integer, String>();
		m.put(1, "M");
		m.put(3, "V");
		m.put(2, "M");
		m.put(4, "A");
		
		System.out.println(m);
		
//		m.remove(1);
		m.replace(1, "N");
		System.out.println(m);
	}

}
