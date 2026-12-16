package lab.reaction;

import lab.action.Gesture;
import lab.action.GestureEvent;
import lab.character.Character;
import lab.event.EventBus;
import lab.relation.Relation;
import lab.relation.RelationService;

public class TrustOnGestureReaction extends Reaction {
  private final RelationService relations;

  public TrustOnGestureReaction(Character character, EventBus bus, RelationService relations) {
    super(character, bus);
    this.relations = relations;
  }

  @Override
  public void register() {
    bus.subscribe(GestureEvent.class, e -> {
      if (!e.target().equals(character)) {
        return;
      }

      Relation current = relations.getRelation(character, e.character());
      Relation next = next(current, e.gesture());

      if (next != current) {
        relations.changeRelation(character, e.character(), next);
      }
    });
  }

  private Relation next(Relation current, Gesture gesture) {
    return switch (gesture) {
      case CALL_BACK -> current == Relation.SCARED ? Relation.WARY : current;
      case CALM -> current == Relation.WARY ? Relation.FRIENDLY : current;
      case TURN_BACK, FOLLOW -> current;
      default -> current;
    };
  }
}
