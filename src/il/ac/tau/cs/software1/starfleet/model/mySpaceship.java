package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A spaceship of any kind. DO NOT CHANGE THIS FILE.
 */
public abstract class mySpaceship implements Spaceship {
	protected String Name;
	protected int CommissionYear;
	protected float MaximalSpeed;
	protected int FirePower;
	protected Set<? extends CrewMember> CrewMembers;
	protected int AnnualMaintenanceCost;

	public mySpaceship(String name, int commissionYear, float maximalSpeed, int firePower, Set<? extends CrewMember> crewMembers, int annualMaintenanceCost) {
		this.Name = name;
		this.CommissionYear = commissionYear;
		this.MaximalSpeed = maximalSpeed;
		this.FirePower = firePower;
		this.CrewMembers = crewMembers;
		this.AnnualMaintenanceCost = annualMaintenanceCost;
	}
	// The name of the ship. It is unique: no two ships have the same name
	public String getName(){
		return this.Name;
	}

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
	public int getCommissionYear(){
		return this.CommissionYear;
	}

	// The maximal speed of the ship, between 0 and 10
	public float getMaximalSpeed(){
		return this.MaximalSpeed;
	}

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	public int getFirePower(){
		return this.FirePower;
	}

	// The crew members of the ship
	public Set<? extends CrewMember> getCrewMembers(){
		return this.CrewMembers;
	}

	// The total cost of maintaining the ship for a year.
	// It is computed in a different way for every kind of ship.
	public int getAnnualMaintenanceCost(){
		return this.AnnualMaintenanceCost;
	}
}
