package StringProgram;

public class VowelsAndConsonants {
	public void count(String name) {
		int a=0;
		int b=0;
		for(int i =0;i<name.length();i++) {
			char cc=name.charAt(i);
			if(cc=='a' || cc=='i' || cc=='e' || cc=='o' || cc=='u') {
				a++;
				
			}
			else {
				b++;
			}
		}
		System.out.println("Vowels :"+a);
		System.out.println("Consonants :"+b);
	}
	public static void main(String[] args) {
		VowelsAndConsonants ob=new VowelsAndConsonants();
		ob.count("mevikkichandrawanshihu");
	}

}
