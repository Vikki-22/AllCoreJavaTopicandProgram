import java.util.Comparator;

class Usingname implements Comparator<employeeComparator> {

	@Override
	public int compare(employeeComparator o1, employeeComparator o2) {
		// TODO Auto-generated method stub
		return o1.getName().compareToIgnoreCase(o2.getName());
	}

}
