import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class main {
	 public static void main(String[] args) {
		ArrayList<Stud> o=new ArrayList<Stud>();
		o.add(new Stud(1, "Vikki", 22));
		o.add(new Stud(5, "Mahi", 20));
		o.add(new Stud(6, "Saurabh", 21));
		o.add(new Stud(2, "Tulsi", 18));
//		System.out.println(o);
		System.out.println(o);
		for(Stud a:o) {
			System.out.println(a);
		}
		
		
		System.out.println("----------------------------------------------------------");
	Collections.sort(o);
	System.out.println(o);
	for(Stud a:o) {
		System.out.println(a);
	}
	}
}
