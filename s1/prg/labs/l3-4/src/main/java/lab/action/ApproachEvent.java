package lab.action;

import lab.event.Event;
import lab.character.Character;

public record ApproachEvent(Character character, Character target) implements Event {
}
