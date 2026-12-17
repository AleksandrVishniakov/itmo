package lab.action;

import lab.event.Event;
import lab.character.Character;

public record NotFireEvent(Character character) implements Event {
}
