package lab.weapon.melee;

import lab.character.Character;

public class Fists extends Melee {
  public Fists() {
    super("кулаки", 2, 0.9);
  }

  @Override
  public void attack(Character target) {
    target.takeDamage(damage);
  }
}
