package lab.reaction;

import lab.action.Gesture;
import lab.action.GestureEvent;
import lab.character.Character;
import lab.event.EventBus;
import lab.movement.MovementEvent;
import lab.movement.MovementService;
import lab.movement.RouteNotFoundException;

public class FollowReaction extends Reaction {
  private final Character master;
  private final MovementService movement;
  private boolean following = false;

  public FollowReaction(Character character, Character master, EventBus bus, MovementService movement) {
    super(character, bus);
    this.master = master;
    this.movement = movement;
  }

  @Override
  public void register() {
    bus.subscribe(GestureEvent.class, e -> {
      if (e.character().equals(master) && e.target().equals(character) && e.gesture() == Gesture.FOLLOW) {
        following = true;
      }
    });

    bus.subscribe(MovementEvent.class, e -> {
      if (!following || !e.character().equals(master)) {
        return;
      }
      try {
        movement.move(character, e.to());
      } catch (RouteNotFoundException ex) {
        following = false;
        System.err.println(ex.getMessage());
      }
    });
  }
}
