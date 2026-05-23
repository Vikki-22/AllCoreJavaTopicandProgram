package Oop_java.Acc.polymorphism;

public class TextmethodOverloading {
public static void main(String[] args) {
	Methodoverloading obj=new Methodoverloading();
	obj.add();
	obj.add(20, 40);
	obj.add(10, 20, 30);
	obj.add(25.5, 20);
	obj.add(20.5, 20.5, 50);
	obj.add("Vikki Chnadrawanshi", 21, "Amgaon");
}
}
