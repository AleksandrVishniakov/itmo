package lab.weapon.melee;

import lab.weapon.Weapon;

public abstract class Melee extends Weapon {
  public Melee(String name, int damage, double accuracy) {
    super(name, damage, accuracy);
  }
}
