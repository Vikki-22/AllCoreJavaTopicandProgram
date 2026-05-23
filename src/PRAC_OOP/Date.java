package PRAC_OOP;

public class Date 
{
 private int date;
 private int month;
 private int year;
 public int getDate() {
	return date;
 }
 public void setDate(int date) {
	this.date = date;
 }
 public int getMonth() {
	return month;
 }
 public void setMonth(int month) {
	this.month = month;
 }
 public int getYear() {
	return year;
 }
 public void setYear(int year) {
	this.year = year;
 }
 public void display() {
	 System.out.println("Your Birthday date is "+date +"/"+month  +"/" +year);
 }
 
 public static void main (String args[])
 {
	  Date o=new Date();
	  o.setDate(22);
	  o.setMonth(05);
	  o.setYear(2004);
	  o.display();
 }
}
