package lab.fight;

import lab.event.Event;
import lab.character.Character;
import lab.weapon.Weapon;

public record GunshotEvent(Character shooter, Weapon weapon) implements Event {
}
