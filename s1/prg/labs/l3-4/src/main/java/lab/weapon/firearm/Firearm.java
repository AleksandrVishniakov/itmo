package lab.weapon.firearm;

import lab.weapon.Weapon;

public abstract class Firearm extends Weapon {
  public Firearm(String name, int damage, double accuracy) {
    super(name, damage, accuracy);
  }

  @Override
  public boolean isLoud() {
    return true;
  }
}
