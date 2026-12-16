package lab.fight;

import lab.event.Event;
import lab.character.Character;

public record CharacterKnockedOutEvent(Character attacker, Character victim) implements Event {
}
