package lab.reaction;

import lab.event.EventBus;
import lab.relation.Relation;
import lab.relation.RelationService;
import lab.action.ShoutEvent;
import lab.character.Character;

public class FearOfShoutReaction extends Reaction {
  private final RelationService relations;

  public FearOfShoutReaction(Character character, EventBus bus, RelationService relations) {
    super(character, bus);
    this.relations = relations;
  }

	@Override
	public void register() {
    bus.subscribe(ShoutEvent.class, e -> {
      relations.changeRelation(character, e.character(), Relation.SCARED);
    });
	}  
}
