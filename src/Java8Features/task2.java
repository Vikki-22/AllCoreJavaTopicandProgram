package Java8Features;

    interface run{
    	 void add(int a, int b);
    }

public class task2 {
	public static void main(String[] args) {
		run ad=(a,b) ->{
			System.out.println(a+b);
		};	
		ad.add(19, 22);
		
	}

}
