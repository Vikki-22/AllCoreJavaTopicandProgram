package Java8Features;

      interface func{
    	  void run();
    	  static void  run2(){
    		  System.out.println("static method automatically executed.... when java program run...");
    	  }
    	  
    	  default void run3() {
    		  System.out.println("can we write the default method in a interface.....");
    	  }
      }
      
public class task6 {
	public static void main(String[] args) {
		func ff= new func() {
			
			@Override
			public void run() {
				System.out.println("Example of  interface");
				
			}
		};
		ff.run();
		func.run2();
		ff.run3();
	}
   
}
