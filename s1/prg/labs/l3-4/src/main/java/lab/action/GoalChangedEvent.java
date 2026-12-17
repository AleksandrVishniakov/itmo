package lab.action;

import lab.character.Character;
import lab.event.Event;
import lab.goal.Goal;

public record GoalChangedEvent(
  Character character,
  Goal goal
) implements Event {};

