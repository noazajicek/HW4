package il.ac.tau.cs.software1.starfleet.model;

/*
 * A crew member of any kind. DO NOT CHANGE THIS FILE.
 */

public abstract class myBasicCrewMember implements CrewMember{

	protected String Name;
	protected int Age;
	protected int YearsOfService;

	public myBasicCrewMember(String name, int age, int years) {
		this.Name = name;
		this.Age = age;
		this.YearsOfService = years;

	}

	// The name of the crew member. It is unique: no two crew members have the same name
	public String getName(){
		return this.Name;
	}

	// The age of the crew member, in Earth years
	public int getAge(){
		return this.Age;
	}

	// The number of years that the crew member has served in the fleet, in Earth years
	public int getYearsInService(){
		return this.YearsOfService;
	}
	
	@Override
	public int hashCode() {
		return this.getName().hashCode();
	}

	@Override
	public boolean equals(Object other) {
		if (this == other) return true;
		if (!(other instanceof CrewMember)) return false;
		CrewMember that = (CrewMember) other;
		return this.getName().equals(that.getName());
	}
}
