package COLLOECTION_FRAMEWORK;
import java.util.ArrayList;

public class TestClass1 {
	public static void main(String[] args) {
		System.out.println("--------------ADD-------------");
		ArrayList a1 =new ArrayList();
		a1.add("Vikki");
		a1.add("Ayan");
		a1.add(2219);
		a1.add("Mahii");
		System.out.println(a1);
		System.out.println("--------------GET-------------");
		System.out.println(a1.size());  //using for loop
		for(int i=0;i<a1.size();i++) {
			System.out.println(a1.get(i));
		}
		System.out.println();
		for (Object b : a1) //Using for each loop
		{
		System.out.println(b);	
		}
		System.out.println("--------------SET-------------");
		a1.set(1, "Pranchal");   //change value means replace the value
		System.out.println(a1);
		System.out.println("--------------ADD INDEX OF-------------");
		a1.add(2, "Ayan"); // add value for given index and shift the value
		System.out.println(a1);
		System.out.println("--------------ADD multiple ArrayList -------------");
		ArrayList a2=new ArrayList();
		a2.add("Rupendra Bisen");
		a2.add("Bhumika patle");
		a2.add(171922);
		a2.add("Saurabh Chandrwanshi");
	}

}
