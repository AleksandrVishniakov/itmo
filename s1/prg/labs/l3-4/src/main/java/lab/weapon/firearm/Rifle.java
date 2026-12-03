package lab.weapon.firearm;

import lab.character.Character;
import lab.weapon.melee.RifleStock;

public class Rifle extends Firearm {
  private RifleStock stock = null;
  
  public Rifle(int damage, double accuracy) {
    super("ружьё", damage, accuracy);
    this.stock = new RifleStock(damage/2, accuracy);
  }

  @Override
  public void attack(Character target) {
    System.out.println(this + " стреляет в " + target);
    target.takeDamage(damage);
  }

  public RifleStock stock() {
    return this.stock;
  }
}
