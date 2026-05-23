package a;

public class Aa 
{
	
 void p() {
		 System.out.println("Default   : Hello C");
	 }	
 public   void q() {
	 System.out.println("Public    : Hello Java");
 }
 protected void r() {
	 System.out.println("Protected : Hello Python");
 }
 private void s() {
	 System.out.println("Private   : Hello JavaScript");
 }
// Main  method Same class Access
 public static void main(String[] args) 
{
    Aa ob=new Aa();
   System.out.println(" Access Specifier Example : ");
   System.out.println("---------------Same Class--------------");
   System.out.println();
   System.out.println(" Access Specifier Example : " ); 
   ob.p();
   ob.q();
   ob.r();
   ob.s();
}
}
