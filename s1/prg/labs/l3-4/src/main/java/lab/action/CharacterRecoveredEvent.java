package lab.action;

import lab.event.Event;
import lab.character.Character;

public record CharacterRecoveredEvent(Character character) implements Event {
}
