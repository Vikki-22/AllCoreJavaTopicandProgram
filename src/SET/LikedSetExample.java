package SET;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LikedSetExample {
	public static void main(String[] args) {
		
	
	Set<String> s=new LinkedHashSet<String>();
	s.add("vikki");
	s.add("Ayan");
	s.add("Pranchal");
	s.add("Bhumi");
	s.add("Ravikant");
	s.add("Vikki");
	s.add("Saurabh");
	s.add("Prince");
	System.out.println(s);
	s.add(null);
	s.add(null);
	System.out.println(s);
	System.out.println(s.size());;
}
}