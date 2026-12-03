package lab.weapon.ranged;

import lab.weapon.Weapon;

public abstract class Ranged extends Weapon {
  public Ranged(String name, int damage, double accuracy) {
    super(name, damage, accuracy);
  }
}
