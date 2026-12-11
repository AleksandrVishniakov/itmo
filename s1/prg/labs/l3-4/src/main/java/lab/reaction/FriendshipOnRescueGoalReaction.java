package lab.reaction;

import lab.action.GoalChangedEvent;
import lab.character.Character;
import lab.event.EventBus;
import lab.goal.Goal;
import lab.relation.Relation;
import lab.relation.RelationService;

public class FriendshipOnRescueGoalReaction extends Reaction {
  private final RelationService relations;
  private final Character victim;

  public FriendshipOnRescueGoalReaction(Character character, Character victim, EventBus bus, RelationService relations) {
    super(character, bus);
    this.relations = relations;
    this.victim = victim;
  }

  @Override
  public void register() {
    bus.subscribe(GoalChangedEvent.class, e -> {
      if (e.goal() == Goal.RESCUE_FRIDAY) {
        relations.changeRelation(character, victim, Relation.FRIENDLY);
      }
    });
  }
}
