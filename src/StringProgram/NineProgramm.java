package StringProgram;

public class NineProgramm {
	public static void main(String[] args) {
		String name="Vikkichandrawanshi";
		String chk="";
		chk+=name.charAt(0);
		System.out.println(name);
		System.out.println(chk);
		for(int i=1;i<name.length();i++) 
		{
			if(name.charAt(i)!=name.charAt(i-1)) {
				chk+=name.charAt(i);
			}
		}
		System.out.println(chk);
		
}
}