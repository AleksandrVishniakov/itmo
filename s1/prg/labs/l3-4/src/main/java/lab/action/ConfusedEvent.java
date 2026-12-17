package lab.action;

import lab.event.Event;
import lab.character.Character;

public record ConfusedEvent(Character character) implements Event {
}
