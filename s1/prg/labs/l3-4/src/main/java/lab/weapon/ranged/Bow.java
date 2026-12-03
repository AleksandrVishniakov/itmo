package lab.weapon.ranged;

import lab.character.Character;

public class Bow extends Ranged {
  public Bow(int damage, double accuracy) {
    super("лук", damage, accuracy);
  }

  @Override
  public void attack(Character target) {
    System.out.println(this + " выпускает стрелу в " + target);
    target.takeDamage(damage);
  }
}
