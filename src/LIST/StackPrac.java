package LIST;

import java.awt.List;
import java.util.Stack;

public class StackPrac 
{
 public static void main(String[] args) {
	Stack<String> ls=new Stack<String>();
	
	
	
	ls.add("Vikki");
	ls.add("Ravikant");
	ls.add("Saurabh");
	ls.add("Prince");
	System.out.println(ls);

   ls.add(2, "mussu");
	System.out.println(ls);
	ls.addFirst("Shashi");
	ls.addLast("Ramkali");
	System.out.println(ls);
	for(String st:ls) {
		System.out.println(st);
		
    System.out.println(	ls.contains("Vikki"));	
	}
    ls.remove(0);
    ls.remove("Ramkali");
  
    
    
	System.out.println(ls);
	ls.removeFirst();
	ls.removeLast();
	System.out.println(ls);
	ls.toArray();
    System.out.println(ls);
    ls.contains("Vikki");
    ls.add("Ramu");
    ls.add("Shushila");
    ls.set(2, "Vikki");
    ls.get(3);
    System.out.println(ls);
}
}
