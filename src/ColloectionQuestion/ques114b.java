package ColloectionQuestion;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class ques114b {
      public static void main(String[] args) {
    	  ArrayList<String> list= new ArrayList<String>();
     	 list.add("vikki");
     	 list.add(null);
     	 list.add("Mahi");
     	 list.add(null);
     	 System.out.println(list);
     	 
     	 list.stream().filter(x->x!=null).collect(Collectors.toList()).forEach(System.out::println);
     	 
     	 
	}
}
