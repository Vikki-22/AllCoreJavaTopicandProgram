package Interface;

public class Teacher extends person implements socailworker,Richman
{
  public int id;
  public String subject;
  public double  salary;
  public int getId() {
	return id;
  }
  public void setId(int id) {
	this.id = id;
  }
  public String getSubject() {
	return subject;
  }
  public void setSubject(String subject) {
	this.subject = subject;
  }
  public double getSalary() {
	return salary;
  }
  public void setSalary(double salary) {
	this.salary = salary;
  }
  @Override
  public void earnMonry() {
	// TODO Auto-generated method stub
	
  }
  @Override
  public void donation() {
	// TODO Auto-generated method stub
	
  }
  @Override
  public void party() {
	// TODO Auto-generated method stub
	  System.out.println("");
	
  }
  @Override
  public void helpToOther() {
	System.out.println("Teacher teach free poor student");
	
  }
  
}
