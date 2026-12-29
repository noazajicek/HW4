package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.List;

public abstract class myBattleShip extends mySpaceship {
    protected List<Weapon> weaponList;
    protected int FirePower;

    public myBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int annualMaintenanceCost, List<Weapon> weaponList) {
        super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost);
        this.weaponList = weaponList;
        this.FirePower = 10 + weaponList.stream().mapToInt(Weapon::getFirePower).sum();
    }

    public List<Weapon> getWeapon() {
        return this.weaponList;
    }

    @Override
    public int getFirePower() {
        return this.FirePower;
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + this.getWeapon();
    }
}