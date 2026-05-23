package ColloectionQuestion;

import java.util.ArrayList;
import java.util.Iterator;

public class ques14a {
         public static void main(String[] args) {
			
        	 ArrayList<String> list= new ArrayList<String>();
        	 list.add("vikki");
        	 list.add(null);
        	 list.add("Mahi");
        	 list.add(null);
        	 System.out.println(list);
        	 
        	 Iterator<String> et= list.iterator();
        	  while(et.hasNext())
        	  {
        		  if(et.next()==null) {
        			  et.remove();
        		  }
        		  
        	  }
        	  System.out.println(list);
		}
}
