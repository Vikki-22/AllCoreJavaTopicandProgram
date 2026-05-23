package QueueExample;

import java.util.LinkedList;
import java.util.Queue;

public class ArrayListQueue {
	
	public static void main(String[] args) {
		Queue<Integer> ob= new LinkedList<Integer>();
		ob.add(20);
		ob.add(10);
		ob.add(30);
		ob.add(50);
		for(Integer i: ob) {
			System.out.println(i);
		}
		System.out.println(ob);
		
	}

}
