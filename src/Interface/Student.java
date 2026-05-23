package Interface;

public class Student extends person implements Richman , socailworker 
{
 public int rollNO;
 public String course;
 public int getRollNO() {
	return rollNO;
 }
 public void setRollNO(int rollNO) {
	this.rollNO = rollNO;
 }
 public String getCourse() {
	return course;
 }
 public void setCourse(String course) {
	this.course = course;
 }
 @Override
 public void helpToOther() {
	System.out.println(" Student help to the other student for give our old book");
	
 }
 @Override
 public void earnMonry() {
	 System.out.println(" Student earn't 50000 rs per month");
	
 }
 @Override
 public void donation() {
	 System.out.println(" Student donate 5000 rs per month");
	
 }
 @Override
 public void party() {
	System.out.println(" Student worst the samosa party");	
 }
 
}
