package SET;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class employee {
	int id;
	String name;
	int age;
	double salary;
	String email;
   
	public employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public employee(int id, String name, int age, double salary, String email) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "employee [id=" + id + ", name=" + name + ", age=" + age + ", salary=" + salary + ", email=" + email
				+ "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(email, id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		employee other = (employee) obj;
		return Objects.equals(email, other.email) || id == other.id;
	}

}

public class EmployeeMain {
	public static void main(String[] args) {
		Set<employee> e = new HashSet<employee>();
		e.add(new employee(1, "Vikki Chandrawanshi", 21, 555000, "vikkichandrawanshi@gmail.com"));
		e.add(new employee(2, "Ravikant", 20, 500000, "ravikant@gmail.com"));
		e.add(new employee(1, "Anuj Chandel", 22, 50000, "vikkichandrawanshi@gmail.com"));
		System.out.println(e);
		for (employee v : e) {
			System.out.println(v);
		
		}
	}

}
