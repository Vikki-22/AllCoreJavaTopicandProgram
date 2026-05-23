package Interface;

public class ABText implements Ainter, Binter
{

	@Override
	public void text() {
		// TODO Auto-generated method stub
		Ainter.super.text();
		Binter.super.text();
	}

	@Override
	public void show() {
		System.out.println("show method A & B");
		
	}
	public static void main(String[] args) 
	{
		ABText obj=new ABText();
		obj.show();
		obj.text();
	}

}
