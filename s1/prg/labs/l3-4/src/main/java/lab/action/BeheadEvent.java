package lab.action;

import lab.event.Event;
import lab.character.Character;

public record BeheadEvent(Character executioner, Character victim) implements Event {
}
