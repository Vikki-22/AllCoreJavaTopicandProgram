package Interface;

public class TextAnonymousClass 
{
public static void main(String[] args) 
{
	AnonymousClass obj=new AnonymousClass() {
		
		@Override
		public void hello() {
			System.out.println(" Example of anonymous class ");
			
		}
		public void world() {
			System.out.println(" Simple interface");
		}
	};
	obj.hello();
	obj.world();
}
}
