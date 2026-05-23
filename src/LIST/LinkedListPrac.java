package LIST;

import java.util.LinkedList;

public class LinkedListPrac 
{
   public static void main(String[] args) {
	LinkedList<String> ls=new LinkedList<>();
	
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
