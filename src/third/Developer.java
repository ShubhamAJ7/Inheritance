package third;

public class Developer extends Employee {
	private String programmingLanguage;

	public Developer(String name, double baseSalary,String programmingLanguage) {
		super(name, baseSalary);
		this.programmingLanguage = programmingLanguage;
	}

	public String getProgrammingLanguage() {
		return programmingLanguage;
	}

	public void setProgrammingLanguage(String programmingLanguage) {
		this.programmingLanguage = programmingLanguage;
	}

}
