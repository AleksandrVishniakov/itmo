package lab;

import lab.character.Bandit;
import lab.character.Friday;
import lab.character.Robinson;
import lab.event.EventBus;
import lab.event.ImmediateEventBus;
import lab.location.Bay;
import lab.location.Shore;
import lab.movement.GraphMovementService;
import lab.movement.MovementEvent;
import lab.movement.MovementProfile;
import lab.movement.MovementService;
import lab.movement.MovementType;
import lab.story.StoryEventListener;

public class Main {
  public static void main(String[] args) {
    EventBus bus = new ImmediateEventBus();
    StoryEventListener _ = new StoryEventListener(bus);
    MovementService movementService = new GraphMovementService(bus);

    Shore shore = new Shore("берег");
    Bay bay = new Bay("бухточка");

    movementService.connectBoth(shore, bay, 50, MovementType.SWIM);

    Robinson robinson = new Robinson(
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            null));
    robinson.setLocation(shore);

    Friday friday = new Friday(
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(14.0)));
    friday.setLocation(bay);

    Bandit bandit = new Bandit(
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(7.0)));
    bandit.setLocation(bay);

    // ---------------- Start -------------------

    bus.subscribe(MovementEvent.class, robinson.watchSwimers(friday, bandit));
    try {
      movementService.move(friday, shore);
      movementService.move(bandit, shore);
    } catch (Exception e) {
      System.err.println(e.toString());
      return;
    }
  }
}
