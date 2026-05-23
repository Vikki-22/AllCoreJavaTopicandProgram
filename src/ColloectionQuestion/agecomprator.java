package ColloectionQuestion;

import java.util.Comparator;

public class agecomprator implements Comparator<Students> {

	@Override
	public int compare(Students o1, Students o2) {
		// TODO Auto-generated method stub
		return o1.age-o2.age;
	}

}
