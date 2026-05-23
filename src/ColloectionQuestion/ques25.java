package ColloectionQuestion;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class ques25 {
	public static void main(String[] args)
	{
		LinkedList<Integer> list=new LinkedList<Integer>(Arrays.asList(1,3,2,1,4,2,5,5,2,7,8,7,8));
		list.stream().sorted((a,b)->b-a).forEach(System.out::println);
	    Map<Integer, Integer> m= new HashMap<Integer, Integer>();
	    
	    
//	    frequency count 
	    for(Integer i:list) {
	    	m.put(i, m.getOrDefault(i, 0)+1);
//	    	list.stream().sorted((a,b)->b-a).forEach(System.out::println);
	    }
	    
	    System.out.println(list);
	    System.out.println(m);
	    
	    
	    
//	    count first non repeating value
	    
	    for(Integer n:list) {
	    	if(m.get(n)==1) {
	    		
	    		System.out.println("First non repeating value  :" +n);
	    		break;
	    	}
	    }
	}

}
