package Interface;

public class TextInterface 
{
 public static void main(String[] args) 
{
	 System.out.println("-------=----Student Object-----------");
	Richman rs = new Student();
	rs.earnMonry();
	rs.donation();
	rs.party();
	System.out.println("--------------------------------------------------------");
	socailworker ss =  new Student();
	ss.helpToOther();
	System.out.println("--------------------------------------------------------");
	Student sss = new Student();
	System.out.println("-------Student Details:-------");
	sss.setName("VIkki Chandrawanshi");
	sss.setAge(21);
	sss.setAdd("Amgaon");
	sss.setMo("91 6263738708");
	sss.setRollNO(101);
	sss.setCourse("CSE");
	
	System.out.println(" Name      :"+sss.getName());
	System.out.println(" Age       :"+sss.getAge());
	System.out.println(" RollNo    :"+sss.getRollNO());
	System.out.println(" Course    :"+sss.getCourse());
	System.out.println(" Address   :"+sss.getAdd());
	System.out.println(" MoNO      :"+sss.getMo());
	sss.earnMonry();
	sss.donation();
	sss.party();
	sss.helpToOther();
	
}
}
