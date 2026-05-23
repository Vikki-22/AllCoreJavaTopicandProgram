package ColloectionQuestion;

import java.util.Comparator;

public class rollnocomprator implements Comparator<Students>{

	@Override
	public int compare(Students o1, Students o2) {
		// TODO Auto-generated method stub
		return o1.roll_no-o2.roll_no;
	}

}
