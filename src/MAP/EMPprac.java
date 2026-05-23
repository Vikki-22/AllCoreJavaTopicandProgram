
package MAP;

   class EMPprac 
{
            String name;
            String branch;
            int age;
			public EMPprac(String name, String branch, int age) {
				super();
				this.name = name;
				this.branch = branch;
				this.age = age;
			}
			public EMPprac() {
				super();
				// TODO Auto-generated constructor stub
			}
			public String getName() {
				return name;
			}
			public void setName(String name) {
				this.name = name;
			}
			public String getBranch() {
				return branch;
			}
			public void setBranch(String branch) {
				this.branch = branch;
			}
			public int getAge() {
				return age;
			}
			public void setAge(int age) {
				this.age = age;
			}
			@Override
			public String toString() {
				return "EMPprac [name=" + name + ", branch=" + branch + ", age=" + age + "]";
			}
            
            
            
            
}
