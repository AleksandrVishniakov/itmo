package lab.character;

import lab.movement.MovementProfile;

public class Bandit extends Character {
  public Bandit(MovementProfile movementProfile) {
    super("дикарь", 100, movementProfile);
  }
}
