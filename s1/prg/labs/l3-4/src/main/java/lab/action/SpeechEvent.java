package lab.action;

import lab.event.Event;
import lab.character.Character;

public record SpeechEvent(Character speaker, Character listener) implements Event {
}
