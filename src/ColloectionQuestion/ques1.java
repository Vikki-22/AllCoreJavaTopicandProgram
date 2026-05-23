package ColloectionQuestion;

import java.util.ArrayList;

public class ques1 {
   public static void main(String[] args) {
	ArrayList<String> ls=new ArrayList<String>();
	ls.add("Vikki");
	ls.add("mahii");
	ls.add("khushi");
	ls.add("pallavi");
	ls.add("manjulika");
	ls.add("sushila");
	System.out.println("Simple :  "+ls);
	System.out.println("------------------------------------------------");
	for(String s:ls) {
		System.out.println(s);
	}
	
	System.out.println();
	System.out.println("------------------------------------------------");
	int left=0;
	int right=ls.size()-1;
	
	while(left<right) {
		String temp = ls.get(left);
        ls.set(left, ls.get(right));
        ls.set(right, temp);
        left++;
        right--;
	}
       
    	System.out.println("------------------------------------------------");
    	System.out.println("Reverse :  "+ls);
    	for(String s:ls) {
    		System.out.println(s);
    	}
	}
}

