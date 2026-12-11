package lab.reaction;

import lab.character.Character;
import lab.event.Event;

public record SwimmingObservedEvent(
  Character observer,
  SwimmingResult victimResult,
  SwimmingResult pursuerResult
) implements Event {
  public record SwimmingResult(Character character, double time){};
}
