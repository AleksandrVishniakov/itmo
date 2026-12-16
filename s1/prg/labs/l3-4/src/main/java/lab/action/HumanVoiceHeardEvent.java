package lab.action;

import lab.event.Event;
import lab.character.Character;

public record HumanVoiceHeardEvent(Character listener, int years) implements Event {
}
