package StringProgram;

public class elevan {
	

	    public static void main(String[] args) {
	        String str = "Java is easy";
	        String[] words = str.split(" ");

	        for (String word : words) {
	            StringBuilder sb = new StringBuilder(word);
	            System.out.print(sb.reverse() + " ");
	        }
	    }
	
	}
