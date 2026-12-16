package lab.action;

import lab.event.Event;
import lab.character.Character;

public record AimEvent(Character attacker, Character target) implements Event {
}
