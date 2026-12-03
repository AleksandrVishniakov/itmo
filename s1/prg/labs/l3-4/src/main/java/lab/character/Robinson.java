package lab.character;

import lab.event.EventBus;
import lab.event.EventHandler;
import lab.goal.Goal;
import lab.goal.GoalChangedEvent;
import lab.inventory.ItemTakenEvent;
import lab.movement.MovementEvent;
import lab.movement.MovementProfile;
import lab.movement.MovementType;
import lab.relation.Relation;
import lab.relation.RelationPolicy;
import lab.relation.RelationService;

public class Robinson extends Character {
  public class RobinsonRelationPolicy extends RelationPolicy {
    private Character victim;
  
    public RobinsonRelationPolicy(RelationService relationService, EventBus eventBus, Character victim) {
      super(relationService, eventBus);
      this.victim = victim;
    }

  	@Override
  	protected void init() {
  	  eventBus.subscribe(GoalChangedEvent.class, e -> {
  	    if (e.goal().equals(Goal.RESCUE_FRIDAY)) {
  	      relationService.changeRelation(e.character(), victim, Relation.FRIENDLY);
  	    }
  	  });

  	  eventBus.subscribe(ItemTakenEvent.class, e -> {
  	    if (e.id().equals("лук")) {
  	      System.out.println(Robinson.this + " заметил, что " + e.character() + " достал " + e.id());
  	    }
  	  });
  	}
  }

  private Goal goal = null;
  private static final class Thoughts {
    public static Double fridaySwimmingTime = null;
    public static Double banditsSwimmingTime = null;
    public static boolean isSwimmingTimePrinted = false;
  }
  
  public Robinson(MovementProfile movementProfile, EventBus eventBus) {
    super("Робинзон", 100, movementProfile, eventBus);
  }

  public void setGoal(Goal goal) {
    this.goal = goal;
    eventBus.notify(new GoalChangedEvent(this, this.goal));
  }

  public void shout() {
    eventBus.notify(new ShoutEvent(this));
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

        if (Thoughts.fridaySwimmingTime != null && Thoughts.banditsSwimmingTime != null && !Thoughts.isSwimmingTimePrinted) {
          Thoughts.isSwimmingTimePrinted = true;
          System.out.printf("%s заметил, что преследователям понадобилось в %.2f раза больше времени\n", this, Thoughts.banditsSwimmingTime / Thoughts.fridaySwimmingTime);
        }
      }
    };
  }
}
