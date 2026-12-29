package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends mySpaceship {
	protected int CargoCapacity;
	protected int PassengerCapacity;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers, (3000 + 5 * cargoCapacity + 3 * passengerCapacity));
		this.CargoCapacity = cargoCapacity;
		this.PassengerCapacity = passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return this.CargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return this.PassengerCapacity;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tCargoCapacity=" + this.getCargoCapacity() + "\n\tPassengerCapacity=" + this.getPassengerCapacity();
	}

	// TODO (Question 3): ships also need toString, equals and hashCode.
	// Decide in which classes they should be written.
}
