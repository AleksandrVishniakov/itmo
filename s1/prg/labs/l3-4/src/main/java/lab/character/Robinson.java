package lab.character;

import lab.event.EventHandler;
import lab.movement.MovementEvent;
import lab.movement.MovementProfile;
import lab.movement.MovementType;

public class Robinson extends Character {
  private static final class Thoughts {
    public static Double fridaySwimmingTime = null;
    public static Double banditsSwimmingTime = null;
  }
  
  public Robinson(MovementProfile movementProfile) {
    super("Робинзон", 100, movementProfile);
  }

  public EventHandler<MovementEvent> watchSwimers(Character victim, Character bandit) {
    return e -> {
      if (e.type().equals(MovementType.SWIM)) {
        if (e.character().equals(victim)) {
          Thoughts.fridaySwimmingTime = e.timeElapsed();
        }

        if (e.character().equals(bandit)) {
          Thoughts.banditsSwimmingTime = e.timeElapsed();
        }

        if (Thoughts.fridaySwimmingTime != null && Thoughts.banditsSwimmingTime != null) {
          System.out.printf("%s заметил, что преследователям понадобилось в %.2f раза больше времени\n\n", this, Thoughts.banditsSwimmingTime / Thoughts.fridaySwimmingTime);
        }
      }
    };
  }
}
