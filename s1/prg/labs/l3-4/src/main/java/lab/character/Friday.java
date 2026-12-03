package lab.character;

import lab.event.EventBus;
import lab.movement.MovementProfile;

public class Friday extends Character {
  public Friday(MovementProfile movementProfile, EventBus eventBus) {
    super("беглец", 100, movementProfile, eventBus);
  }

  public void listenShouts() {
    eventBus.subscribe(ShoutEvent.class, e -> {
      System.out.print("Услышав крики " + e.character() + ", " + this + " оглянулся");
    });
  }
}
