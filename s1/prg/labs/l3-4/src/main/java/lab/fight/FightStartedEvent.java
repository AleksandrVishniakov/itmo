package lab.fight;

import lab.event.Event;
import lab.character.Character;

public record FightStartedEvent(Character first, Character second) implements Event {}
