package lab.goal;

import lab.character.Character;
import lab.event.Event;

public record GoalChangedEvent(
  Character character,
  Goal goal
) implements Event {};
