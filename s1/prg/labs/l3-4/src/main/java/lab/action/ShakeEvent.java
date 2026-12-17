package lab.action;

import lab.event.Event;
import lab.character.Character;

public record ShakeEvent(Character character) implements Event {
}
