package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Bomber extends myBattleShip {
	private int numberOfTechnicians;

	public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {

		if(numberOfTechnicians > 5){
			numberOfTechnicians = 5;
		}
		else if(numberOfTechnicians < 0){
			numberOfTechnicians = 0;
		}
		else{
			this.numberOfTechnicians = numberOfTechnicians;
		}

		int weaponsCost = weapons.stream().mapToInt(Weapon::getAnnualMaintenanceCost).sum();
		int annualMaintenanceCost = 5000 + weaponsCost * (10 - numberOfTechnicians) / 10;
		super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost, weapons);

	}

	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {
		return this.numberOfTechnicians;
	}
}
