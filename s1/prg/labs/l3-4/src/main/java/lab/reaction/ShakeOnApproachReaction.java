package lab.reaction;

import lab.action.ActionService;
import lab.action.ApproachEvent;
import lab.character.Character;
import lab.event.EventBus;
import lab.relation.Relation;
import lab.relation.RelationService;

public class ShakeOnApproachReaction extends Reaction {
  private final RelationService relations;
  private final ActionService actions;

  public ShakeOnApproachReaction(Character character, EventBus bus, RelationService relations, ActionService actions) {
    super(character, bus);
    this.relations = relations;
    this.actions = actions;
  }

  @Override
  public void register() {
    bus.subscribe(ApproachEvent.class, e -> {
      if (!e.character().equals(character)) {
        return;
      }
      if (relations.getRelation(character, e.target()) != Relation.FRIENDLY) {
        actions.shake(character);
      }
    });
  }
}
