import java.util.Set;
import java.util.TreeSet;

public class treehashSetExample { 
        public static void main(String[] args) {
			Set<Integer> ob=new TreeSet<Integer>();
			ob.add(20);
			ob.add(50);
			ob.add(60);
			ob.add(10);
			ob.add(30);
			ob.add(40);
			System.out.println(ob);
			for(Integer n: ob) {
				System.out.println(n);
			}
		}
}
