import java.util.Comparator;

class ComparatorTest implements Comparator<employeeComparator>{

	@Override
	public int compare(employeeComparator e1, employeeComparator e2) {
		// TODO Auto-generated method stub
		return e1.getId()-e2.getId();
	}

}
