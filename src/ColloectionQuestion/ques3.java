package ColloectionQuestion;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public class ques3 {
	public static void main(String[] args) {
		
	        ArrayList<String> list= new ArrayList<String>(Arrays.asList("A", "B", "A", "C", "B", "A"));

	        Map<String, Long> counts = ((Collection<String>) list).stream()
	            .collect(Collectors.groupingBy(e -> e, Collectors.counting()));

	        System.out.println(counts); 
	    
	}

}
