package Interface;

public class Businessmen extends person implements Richman,socailworker
{
  public String Business;

  public String getBusiness() {
	return Business;
  }

  public void setBusiness(String business) {
	Business = business;
  }

  @Override
  public void helpToOther() {
//	 TODO Auto-generated method stub
	  System.out.println("businessmen provide the work for poor mans");
	
  }

  @Override
  public void earnMonry() {
	// TODO Auto-generated method stub
	  System.out.println("businessmen earn't 50000 carore per month");
	
  }

  @Override
  public void donation() {
	// TODO Auto-generated method stub
	  System.out.println("businessmen donate every month 50 carore");
	
  }

  @Override
  public void party() {
	// TODO Auto-generated method stub
	  System.out.println("businessmen plan the party everymonth");
	
  }
  
}
