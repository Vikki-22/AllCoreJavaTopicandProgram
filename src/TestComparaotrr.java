import java.util.ArrayList;
import java.util.Collections;

public class TestComparaotrr {
      public static void main(String[] args) {
		
    	  
    	  ArrayList<employeeComparator> o=new ArrayList<employeeComparator>();
  //  		System.out.println(o);
    	  o.add(new employeeComparator(1, "Ramu", 20));
    	  o.add(new employeeComparator(5, "kallu", 22));
    	  o.add(new employeeComparator(6, "Ramu", 20));
    	  o.add(new employeeComparator(3, "Annu", 22));
  		System.out.println(o);
  		for(employeeComparator a:o) {
  			System.out.println(a);
  		}
  		
  		
  		System.out.println("----------------------------------------------------------");
  		Collections.sort(o, new ComparatorTest());
  	System.out.println(o);
  	for(employeeComparator a:o) {
  		System.out.println(a);
  		
  		
	}
  	
	System.out.println("----------------------------------------------------------");
		Collections.sort(o, new Usingname());
	System.out.println(o);
	for(employeeComparator a:o) {
		System.out.println(a);
		
		
	}
}}
