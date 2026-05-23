package StringProgram;

public class tenProgram {
      public static void main(String[] args) {
		String name="qwertyuiiiiiiiopasdfghjklzxcvbnm";
		
		
		for(int i=0;i<name.length();i+=5) {
			int a= Math.min(i+5, name.length());
			System.out.println(name.substring(i, a));		}
	}
}
