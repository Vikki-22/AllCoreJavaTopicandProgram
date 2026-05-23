package PRAC_OOP;
class student
{
String name;
String grade;
String course;
public student(String name, String frade) {
	super();
	this.name = name;
	this.grade = frade;
}
public String getCourse() {
	return course;
}
public void setCourse(String course) {
	this.course = course;
}

public void display() {
	System.out.println(" name  "+name);
	System.out.println(" Grade  "+grade);
	System.out.println(" course  "+course);
}
}
public class students {
	public static void main(String args[]) {
		student ob=new student("Vikki", "A+");
		ob.setCourse("DBMS");
		ob.setCourse("java");
		ob.display();
	}

}
