package LIST;

import java.util.ArrayList;
import java.util.Collections;

public class TestArrayList 
{
public static void main(String args[])
{
 ArrayList<String> ob=new ArrayList<String>();
 
ob.add("Vikki");
ob.add(1, "Rahul");
ob.add("Ayan");
ob.add("Kamal");
System.out.println(ob);
ob.set(3,"Ravi");
System.out.println(ob);

ob.get(3);
Collections.sort(ob);
System.out.println(ob);

System.out.println(ob.contains("Ayan"));
System.out.println(ob.contains("Ram"));


ob.add("Maniya Singh");
ob.add("Anuj Chandel");
System.out.println("--------------------------------------------------------");
System.out.println(ob);
for(String s: ob) 
	
{
	System.out.println(s);
}




}
}
