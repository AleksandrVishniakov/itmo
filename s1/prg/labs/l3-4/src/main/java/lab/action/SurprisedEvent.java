package lab.action;

import lab.event.Event;
import lab.character.Character;

public record SurprisedEvent(Character character, Character target) implements Event {
}
