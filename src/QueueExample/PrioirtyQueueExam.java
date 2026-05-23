package QueueExample;

import java.util.Collections;
import java.util.PriorityQueue;

public class PrioirtyQueueExam {
     public static void main(String[] args) {
		PriorityQueue<String> s= new PriorityQueue<String>(Collections.reverseOrder());
		
		s.add("Ram");
		s.add("Lakhan");
		s.add("Sumit");
		s.add("Lalu");
		s.add("Mani");
		System.out.println(s);
		
		for(String n:s) {
			System.out.println(n);
		}
				
     }
}
