package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {
	static int StealthCruiserCount = 0;
	static final int STAELTH_CRUISER_FACTOR = 50;
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		++StealthCruiserCount;
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		int cost = this.getAnnualMaintenanceCost() + STAELTH_CRUISER_FACTOR * StealthCruiserCount;
		this.AnnualMaintenanceCost = cost;
	}

	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		++StealthCruiserCount;
		this(name, commissionYear, maximalSpeed, crewMembers, List.of(new Weapon("Laser Cannons", 10, 100)));
	}
}
