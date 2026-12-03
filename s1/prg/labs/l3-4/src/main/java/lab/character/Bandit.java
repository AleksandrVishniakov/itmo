package lab.character;

import lab.event.EventBus;
import lab.movement.MovementProfile;

public class Bandit extends Character {
  public Bandit(MovementProfile movementProfile, EventBus eventBus) {
    super("дикарь", 100, movementProfile, eventBus);
  }
}
