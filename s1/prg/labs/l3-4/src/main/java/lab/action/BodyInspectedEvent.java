package lab.action;

import lab.event.Event;
import lab.character.Character;

public record BodyInspectedEvent(Character inspector, Character body) implements Event {
}
