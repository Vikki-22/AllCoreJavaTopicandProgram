package Java8Features;

import java.util.ArrayList;
import java.util.Arrays;

public class task7 {
    public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<Integer>(Arrays.asList(10,30,20,50,40,80,5,15));
		
		System.out.println(list);
		list.stream()
		.filter(x->x%2==0).forEach(System.out::println);
		
		
		System.out.println(list);
		
		
		list.stream().map(x->x*x).forEach(System.out::println);
		  
		System.out.println(list);
		
		list.stream().sorted((a,b)->b-a).forEach(System.out::println);
		
		list.stream().count();

	}
}
