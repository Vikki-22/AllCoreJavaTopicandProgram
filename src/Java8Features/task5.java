package Java8Features;
interface functionall{
	void test();
}
public class task5 {
    public static void main(String[] args) {
		functionall f=new functionall() {
			
			@Override
			public void test() {
				System.out.println("Example of functional interface.......");
				
			}
		};
			
			
		f.test();
	}
}
