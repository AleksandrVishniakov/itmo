package lab.weapon.melee;

import lab.character.Character;

public class RifleStock extends Melee {
  public RifleStock(int damage, double accuracy) {
    super("приклад ружья", damage, accuracy);
  }

  @Override
  public void attack(Character target) {
    System.out.println(target + " получает удар от " + this);
    target.takeDamage(damage);
  }
}
