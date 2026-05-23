package ColloectionQuestion;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ques6 {
     public static void main(String[] args) {
    	 List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
         List<Integer> list2 = Arrays.asList(3, 4, 5, 6);
         
         
         Set<Integer> un=new HashSet<Integer>();
         
         un.addAll(list1);
         un.addAll(list2);
         System.out.println(un);
	}
}
