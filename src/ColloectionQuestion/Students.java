package ColloectionQuestion;

public class Students {
	String namee;
	int age;
	String course;
	int roll_no;
	public Students(String namee, int age, String course, int roll_no) {
		super();
		this.namee = namee;
		this.age = age;
		this.course = course;
		this.roll_no = roll_no;
	}
	public Students() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getNamee() {
		return namee;
	}
	public void setNamee(String namee) {
		this.namee = namee;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getRoll_no() {
		return roll_no;
	}
	public void setRoll_no(int roll_no) {
		this.roll_no = roll_no;
	}
	@Override
	public String toString() {
		return "Students [namee=" + namee + ", age=" + age + ", course=" + course + ", roll_no=" + roll_no + "]";
	}
	
}
