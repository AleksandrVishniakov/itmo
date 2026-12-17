package lab.reaction;

import lab.event.EventBus;
import lab.fight.FightFinishedEvent;
import lab.relation.Relation;
import lab.relation.RelationService;
import lab.character.Character;

public class FearOfWinnerReaction extends Reaction {
	private final RelationService relations;

	public FearOfWinnerReaction(Character character, EventBus bus, RelationService relations) {
		super(character, bus);
		this.relations = relations;
	}

	@Override
	public void register() {
		bus.subscribe(FightFinishedEvent.class, e -> {
			if (character.isAlive()) {
				relations.changeRelation(character, e.winner(), Relation.SCARED);
			}
		});
	}
}
