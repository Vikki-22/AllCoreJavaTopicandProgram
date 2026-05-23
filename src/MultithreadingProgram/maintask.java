package MultithreadingProgram;
class task1 extends Thread{
	public void run() 
	{
		for(int a=0;a<=10;a++) {
			System.out.println(" Task 1   :"+a);
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
	
}


class task2 extends Thread{
	public void run() 
	{
		for(int a=10;a>=0;a--) {
			System.out.println(" Task 2   :"+a);
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
		}
	}
	
}

public class maintask {
	public static void main(String[] args) {
		task1 t1= new task1();
		task2 t2= new task2();
		t1.start();
		t2.start();
		
		
		
	}

}
