package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends myBattleShip {
	final static int CYLON_RAIDER_COST = 3500;
	final static int CYLON_RAIDER_SPEED_FACTOR = 1200;
	final static int CYLON_RAIDER_CREW_FACTOR = 500;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers,
				CYLON_RAIDER_COST
						+ weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum()
						+ CYLON_RAIDER_CREW_FACTOR * crewMembers.size()
						+ (int)(CYLON_RAIDER_SPEED_FACTOR * maximalSpeed),
				weapons);
	}

}
