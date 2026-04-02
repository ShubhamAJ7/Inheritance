package third;

public class Employee {
	private String name;
	private double baseSalary;
	
	public void displayInfo() {
		System.out.println("Employee Name : "+ name);
		System.out.println("Employee Salary : "+ baseSalary);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}

	public Employee(String name, double baseSalary) {
		super();
		this.name = name;
		this.baseSalary = baseSalary;
	}
	
	
}
