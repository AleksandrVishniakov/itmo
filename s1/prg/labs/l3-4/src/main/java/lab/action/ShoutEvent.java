package lab.action;

import lab.event.Event;
import lab.character.Character;

public record ShoutEvent(Character character) implements Event {}

