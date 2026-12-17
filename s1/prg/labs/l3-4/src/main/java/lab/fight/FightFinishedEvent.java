package lab.fight;

import lab.event.Event;
import lab.character.Character;

public record FightFinishedEvent(
  Character winner,
  Character loser
) implements Event{};
