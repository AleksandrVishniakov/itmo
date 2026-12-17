package lab.fight;

import lab.event.Event;
import lab.character.Character;

public record CharacterKilledEvent(Character killer, Character victim) implements Event {}
