package PRAC_OOP;

import java.util.ArrayList;

import Interface.Student;

class sc{
	
	ArrayList<String> Students= new ArrayList<String>();
	ArrayList<String> Teachers= new ArrayList<String>();
	
	void addstu(String name) 
	{
		Students.add(name);
	}
	
	void removestu(String name) 
	{
		Students.remove(name);
	}
	
	void addteacher(String name) 
	{
		Teachers.add(name);
	}
	
	void removeteacher(String name) 
	{
		Teachers.remove(name);
	}
	
	
	void teacherDisplay() {
		System.out.println("teacher "+Teachers);
		System.out.println("Student "+Students);
	}
}
public class School {
	public static void main(String args[])
	{
	 sc ob=new sc();
	 ob.addstu("vikki");
	 ob.addteacher("vikki");
	 ob.teacherDisplay();
	}

}
