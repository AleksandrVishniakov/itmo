package lab.fight;

import lab.event.Event;
import lab.character.Character;
import lab.weapon.Weapon;

public record MissEvent(Character attacker, Weapon weapon) implements Event {}


