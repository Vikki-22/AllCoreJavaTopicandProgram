package Java8Features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class task3 {
	public static void main(String[] args) {
		ArrayList<Integer> ls=new  ArrayList<Integer>(Arrays.asList(10,20,30,40,50));
		
		System.out.println(ls);
		Collections.sort(ls, (a,b)->b-a);
		System.out.println(ls);
	}

}
