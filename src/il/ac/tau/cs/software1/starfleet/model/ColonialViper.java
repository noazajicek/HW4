package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myBattleShip {
	final static int COLONIAL_VIPER_COST = 4000;
	final static int COLONIAL_VIPER_SPEED_FACTOR = 500;
	final static int COLONIAL_VIPER_CREW_FACTOR = 500;

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers,
				COLONIAL_VIPER_COST
						+ weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum()
						+ COLONIAL_VIPER_CREW_FACTOR * crewMembers.size()
						+ (int)(COLONIAL_VIPER_SPEED_FACTOR * maximalSpeed),
				weapons);
	}
}
