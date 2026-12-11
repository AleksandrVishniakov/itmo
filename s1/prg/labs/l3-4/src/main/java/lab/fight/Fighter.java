package lab.fight;

import lab.character.Character;
import lab.weapon.Weapon;
import lab.weapon.melee.Fists;

public record Fighter(Character character, Weapon weapon) {
  public Fighter {
    if (weapon == null) {
      weapon = new Fists();
    }
  }
}
