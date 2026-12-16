package lab.reaction;

import lab.action.ActionService;
import lab.character.Character;
import lab.event.EventBus;
import lab.goal.Goal;
import lab.relation.Relation;
import lab.relation.RelationChangedEvent;

public class WantServeOnFriendshipReaction extends Reaction {
  private final Character master;
  private final ActionService actions;
  private boolean sworn = false;

  public WantServeOnFriendshipReaction(Character character, Character master, EventBus bus, ActionService actions) {
    super(character, bus);
    this.master = master;
    this.actions = actions;
  }

  @Override
  public void register() {
    bus.subscribe(RelationChangedEvent.class, e -> {
      if (sworn) {
        return;
      }
      if (!e.character().equals(character) || !e.target().equals(master)) {
        return;
      }
      if (e.relation() != Relation.FRIENDLY) {
        return;
      }

      sworn = true;
      actions.wantServe(character, master);
      actions.assignGoal(character, Goal.SERVE_ROBINSON);
    });
  }
}
