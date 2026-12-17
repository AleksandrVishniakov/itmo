package lab.fight;

import lab.event.Event;
import lab.character.Character;

public record FightStalemateEvent(Character first, Character second) implements Event {}



