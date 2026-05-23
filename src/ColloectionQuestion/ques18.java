package ColloectionQuestion;

import java.awt.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class ques18 {
	public static void main(String[] args) {
//		java.util.List<Integer> list = Arrays.asList(1,2,3,4,2,5,3,6,1);
		
//	    ArrayList<Integer> ls2= new ArrayList<Integer>();
//		Set<Integer> s=new LinkedHashSet<Integer>(list);
//		System.out.println(s);
		
		
		
		 java.util.List<Integer> list = Arrays.asList(1,2,3,4,2,5,3,6,1);

	        Set<Integer> seen = new HashSet<>();
	        Set<Integer> duplicates = new HashSet<>();

	        for(Integer num : list){
	            if(!seen.add(num)){  
	                duplicates.add(num);
	            }
	        }

	        System.out.println(duplicates);
	    }
	}


