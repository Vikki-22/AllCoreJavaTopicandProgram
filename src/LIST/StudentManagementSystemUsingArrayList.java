package LIST;

import java.util.ArrayList;
import java.util.Scanner;

class student{
	int id;
	String name;
	public student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}
public class StudentManagementSystemUsingArrayList {
public static void main(String args[]) {
	
	ArrayList<student> ob= new ArrayList<student>();
	 Scanner sc= new Scanner(System.in);
	 
	 while(true) {
		 System.out.println("\n 1. Add Student");
		 System.out.println(" 2. Search Student");
		 System.out.println(" 3. Display Student");
		 System.out.println(" 4. Update Student");
		 System.out.println(" 5. Delete Student");
		 System.out.println(" 6. Size Student");
		 System.out.println(" 7. Exit");
		 
		 
		 System.out.println("Enter your choice ----");
		 int choice = sc.nextInt();
		 System.out.println();
		 
		 switch(choice) 
		 {
		    case 1:
			System.out.println("Enter the id of student--");
			
			int sid=sc.nextInt();
			sc.nextLine();
//			String sname=sc.nextLine();
			System.out.println("Enter the Name of student--");
			String sname=sc.nextLine();
			ob.add(new student(sid, sname));
			System.out.println("Student Added !");
			break;
		    case 2:
		    	System.out.println("Enter the id of student for search");
		    	int tid=sc.nextInt();
		    	boolean found=false;
		    	for(student s: ob) {
		    	    if(tid == s.id) {
		    	        found = true;
		    	        System.out.println("Student found");
		    	        System.out.println("ID = " + s.id + " Name = " + s.name);
		    	        break;
		    	    }
		    	}

		    	if(!found) {
		    	    System.out.println("Student not found....!");
		    	
		    	 }
		    	 break;
		    case 3:
		    	for(student s: ob)
		    	{
		    		System.out.println( " Id ="+s.id +"  Name ="+s.name);
		    	}
		    	break;
		    	
		    case 4:
		    	System.out.println("Enter the id");
		    	int iid = sc.nextInt();
		    	sc.nextLine(); 

		    	boolean updated = false;

		    	for(int i=0; i<ob.size(); i++) {
		    	    if(ob.get(i).id == iid) {
		    	        System.out.println("Enter new name:");
		    	        String stu = sc.nextLine();

		    	        ob.set(i, new student(iid, stu)); 
		    	        System.out.println("Updated!");
		    	        updated = true;
		    	        break;
		    	    }
		    	}
                 
		    	if(!updated) {
		    	    System.out.println("Student not found!");
		    	}
		    	break;
		    case 5:
		    	System.out.println("enter the no");
		    	int ssid = sc.nextInt();
		    	boolean deleted = false;

		    	for(int i=0; i<ob.size(); i++) {
		    	    if(ob.get(i).id == ssid) {
		    	        ob.remove(i); 
		    	        System.out.println("Deleted Successfully!");
		    	        deleted = true;
		    	        break;
		    	    }
		    	}

		    	if(!deleted) {
		    	    System.out.println("Student not found!");
		    	}
		    	break;
		    case 6:
		    	System.out.println(" total size of student" +ob.size());
		    	break;
		    	
		    case 7:
		    	System.exit(0);


		    default:
                System.out.println("Invalid Choice");
		    	
		    	
		    	 
		    	
		    	
		    
		 }
	 }
}
}
