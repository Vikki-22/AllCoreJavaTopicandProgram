package ColloectionQuestion;

import java.util.HashMap;
import java.util.Map;

public class ques24a {
	public static void main(String[] args) {
		Map<Integer, String> map= new HashMap<Integer, String>();
		map.put(1, "A");
		map.put(3, "C");
		map.put(2, "D");
		map.put(4, "E");
		
		map.forEach((key,value)->{
			System.out.println(key +"  :  " + value);
		});
	}

}
