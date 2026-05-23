
package StringProgram;

public class fifteen {
	public void chekstr(String a) {
		 boolean n=false;
		 String s="Java is programming langauge";
		 if(s.equals(a)){
			 n=true;
             System.out.println(" both are same");
		 }
		
		
	}
	
	public static void main(String[] args) {
		fifteen ob=new fifteen();
		ob.chekstr("Java is programming langauge");
	}

}
