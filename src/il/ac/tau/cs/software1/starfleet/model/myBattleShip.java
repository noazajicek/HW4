package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.List;

public class myBattleShip extends mySpaceship {
    protected List<? extends Weapon> weaponList;
    protected int FirePower;

    public myBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int annualMaintenanceCost, List<? extends Weapon> weaponList) {
        super(name, commissionYear, maximalSpeed, crewMembers, annualMaintenanceCost);
        this.weaponList = weaponList;
        this.FirePower = 10 + weaponList.stream().mapToInt(Weapon::getFirePower).sum();
    }

    public List<? extends Weapon> getWeapon() {
        return this.weaponList;
    }

    @Override
    public int getFirePower() {
        return this.FirePower;
    }
}