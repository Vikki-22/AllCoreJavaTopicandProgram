package WrapperClass;
class data<T>
{
	T data;

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
	
}
public class simplemain 
{
public static void main(String args[]) 
{
   data <Integer> ob=new data();
   ob.setData(100);
   System.out.println(ob.getData());
   
   data <String> ob2=new data();
   ob2.setData("Vikki Chandrawanshi");
   System.out.println(ob2.getData());
}


}
