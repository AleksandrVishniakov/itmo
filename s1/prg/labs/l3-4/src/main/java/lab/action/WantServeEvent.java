package lab.action;

import lab.event.Event;
import lab.character.Character;

public record WantServeEvent(Character servant, Character master) implements Event {
}
