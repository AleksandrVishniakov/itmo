package lab.fight;

import lab.event.Event;
import lab.character.Character;
import lab.weapon.Weapon;

public record AttackEvent(Character attacker, Weapon weapon, Character target) implements Event {}

