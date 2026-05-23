package WrapperClass;

 class Gene <T>{
T data;
 public Gene(T data) {
	 this.data=data;
 }
 
 public String toString() 
 {
//	 return "Simple ["+data +"]";
	 return ""+ data;
 }
 public static void main(String arfs[])
 {
	 Gene<Integer> s= new  Gene(10);
	 System.out.println(s);
	 
 }
 }
 
