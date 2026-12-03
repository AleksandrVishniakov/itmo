package lab.weapon.melee;

import lab.character.Character;

public class Tesak extends Melee {
  public Tesak(int damage, double accuracy) {
    super("тесак", damage, accuracy);
  }

  @Override
  public void attack(Character target) {
    System.out.println(this + " отрубает голову " + target);
    target.takeDamage(damage);
  }
}
