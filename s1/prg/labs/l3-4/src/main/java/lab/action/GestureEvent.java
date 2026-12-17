package lab.action;

import lab.event.Event;
import lab.character.Character;

public record GestureEvent(Character character, Character target, Gesture gesture) implements Event {}
