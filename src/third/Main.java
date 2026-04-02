package third;

public class Main {

	public static void main(String[] args) {
		Developer developer = new Developer("Raju", 100, "Java");
		Manager manager =  new Manager("Raju", 100,2);
		System.out.println(developer.getBaseSalary());
		System.out.println(manager.getName());
		
	}
}
