package MultithreadingProgram;

public class test {
   public static void main(String[] args) throws InterruptedException {
	   System.out.println(Thread.currentThread().getName());
		System.out.println(Thread.MIN_PRIORITY);
		System.out.println(Thread.MAX_PRIORITY);
		System.out.println(Thread.NORM_PRIORITY);
		System.out.println(Thread.currentThread().getPriority());
		
		System.out.println("------------------------------------");
		
		   System.out.println(Thread.currentThread().getName());

		
		Thread.currentThread().setName("Ayan_Thread");
		System.out.println(Thread.currentThread().getName());
		Thread.sleep(1000);
		System.out.println("Hello World");
		
}
}
