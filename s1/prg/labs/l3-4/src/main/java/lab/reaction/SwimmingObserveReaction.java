package lab.reaction;

import lab.character.Character;
import lab.event.EventBus;
import lab.movement.MovementEvent;
import lab.movement.MovementType;

public class SwimmingObserveReaction extends Reaction {
  private final Character victim;
  private final Character pursuer;

  private Double victimTime;
  private Double pursuerTime;
  private boolean reported;

  public SwimmingObserveReaction(
      Character observer,
      Character victim,
      Character pursuer,
      EventBus bus) {
    super(observer, bus);
    this.victim = victim;
    this.pursuer = pursuer;
  }

  @Override
  public void register() {
    bus.subscribe(MovementEvent.class, e -> {
      if (e.type() != MovementType.SWIM) {
        return;
      }
      if (e.character().equals(victim)) {
        victimTime = e.timeElapsed();
      }
      if (e.character().equals(pursuer)) {
        pursuerTime = e.timeElapsed();
      }
      if (!reported && victimTime != null && pursuerTime != null) {
        reported = true;
        bus.notify(new SwimmingObservedEvent(
          character,
          new SwimmingObservedEvent.SwimmingResult(victim, victimTime),
          new SwimmingObservedEvent.SwimmingResult(pursuer, pursuerTime)
        ));
      }
    });
  }
}
