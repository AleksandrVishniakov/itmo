package lab;

import java.util.List;

import lab.character.Bandit;
import lab.character.Friday;
import lab.character.Robinson;
import lab.event.EventBus;
import lab.event.ImmediateEventBus;
import lab.fight.Fight;
import lab.goal.Goal;
import lab.location.Bay;
import lab.location.Mountain;
import lab.location.Shore;
import lab.movement.GraphMovementService;
import lab.movement.MovementEvent;
import lab.movement.MovementProfile;
import lab.movement.MovementService;
import lab.movement.MovementType;
import lab.story.StoryEventListener;
import lab.weapon.firearm.Rifle;
import lab.storage.Item;

public class Main {
  public static void main(String[] args) {
    EventBus bus = new ImmediateEventBus();
    StoryEventListener _ = new StoryEventListener(bus);
    MovementService movementService = new GraphMovementService(bus);

    Shore shore = new Shore("берег");
    Bay bay = new Bay("бухточка");
    Mountain mountain = new Mountain("гора");

    movementService.connectBoth(shore, bay, 50, MovementType.SWIM);
    movementService.connect(mountain.top(), mountain.foothill(), 30, MovementType.RUN_DOWNSTAIRS);
    movementService.connect(mountain.foothill(), mountain.top(), 30, MovementType.CLIMP_UP);
    movementService.connect(mountain.top(), mountain.otherSide(), 30, MovementType.GO_DOWN);
    movementService.connectBoth(mountain.otherSide(), shore, 100, MovementType.RUN);

    List<Item> rifles = List.of(new Rifle(140, 0.7), new Rifle(140, 0.7));
    
    mountain.foothill().put("ружья", rifles);
    
    Robinson robinson = new Robinson(
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            null), bus);
    robinson.setLocation(mountain.top());

    Friday friday = new Friday(
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(14.0)), bus);
    friday.setLocation(bay);

    Bandit bandit = new Bandit(
        new MovementProfile(
            Double.valueOf(5),
            Double.valueOf(20.0),
            Double.valueOf(7.0)), bus);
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
    System.out.println();

    robinson.setGoal(Goal.RESCUE_FRIDAY);
    System.out.println();

    try {
      movementService.move(robinson, mountain.foothill());
      robinson.pickUp("ружья");
      movementService.move(robinson, mountain.top());
      movementService.move(robinson, mountain.otherSide());
      movementService.move(robinson, shore);
    } catch (Exception e) {
      System.err.println(e.toString());
      return;
    }
    System.out.println();

    friday.listenShouts();
    robinson.shout();


    Rifle rifle1 = (Rifle) robinson.getInventory().getOne("ружья");
    Fight fight1 = new Fight(robinson, rifle1.stock(), bandit, null, false);
    fight1.go();
  }
}
