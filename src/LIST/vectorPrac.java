package LIST;

import java.util.Vector;

public class vectorPrac {
public static void main(String[] args) {
	Vector<String> vc= new Vector<String>();
	vc.add("Vikki");
	vc.add("Ramu");
	vc.add("Hanu");
	vc.add("Preete");
	vc.remove("Vikki");
  
    
    
	System.out.println(vc);
	
	System.out.println(vc);
	vc.toArray();
    System.out.println(vc);
    vc.contains("Vikki");
    vc.add("Ramu");
    vc.add("Shushila");
    vc.set(2, "Vikki");
    vc.get(3);
    System.out.println(vc);
}
}
