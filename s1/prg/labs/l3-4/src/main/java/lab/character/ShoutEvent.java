package lab.character;

import lab.event.Event;

public record ShoutEvent(Character character) implements Event {}
