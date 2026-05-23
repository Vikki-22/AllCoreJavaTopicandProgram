package QueueExample;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class ArrayDqueueExample {

	
	public static void main(String[] args) {
		ArrayDeque<Integer> ob= new ArrayDeque<Integer>();
				
		ob.add(20);
		ob.add(10);
		ob.add(30);
		ob.addFirst(70);
		ob.addLast(80);
		ob.add(50);
		System.out.println(ob);
		for(Integer i: ob) {
			System.out.println(i);
		}
		
		ob.remove();
		ob.remove();
		ob.removeFirst();
		System.out.println(ob);
		
	}
}
