package lab.movement;

import lab.location.Location;
import lab.character.Character;
import lab.event.Event;

public record MovementEvent(
  Character character,
  Location from,
  Location to,
  double timeElapsed,
  MovementType type
) implements Event {};
