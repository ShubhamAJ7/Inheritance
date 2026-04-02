package third;

public class Manager extends Employee{
	private int teamSize;

	public int getTeamSize() {
		return teamSize;
	}

	public void setTeamSize(int teamSize) {
		this.teamSize = teamSize;
	}

	public Manager(String name, double baseSalary,int teamSize) {
		super(name, baseSalary);
		this.teamSize = teamSize;
	}

}
