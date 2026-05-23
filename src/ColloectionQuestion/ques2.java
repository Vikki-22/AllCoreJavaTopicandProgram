package ColloectionQuestion;

import java.util.ArrayList;

public class ques2 {
    public static void main(String[] args) {
		ArrayList<Integer> old=new ArrayList<Integer>();
		old.add(10);
		old.add(20);
		old.add(40);
		old.add(30);
		old.add(50);
		old.add(20);
		old.add(10);
		old.add(40);
		
		ArrayList<Integer> nn=new ArrayList<Integer>();
		
		System.out.println(old);
		for(int element:old) {
			if(!nn.contains(element)) {
				nn.add(element);
			}
		}
		
		System.out.println(nn);
		
    
    }
}
