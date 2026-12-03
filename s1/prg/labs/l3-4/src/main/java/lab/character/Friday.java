package lab.character;

import lab.event.EventBus;
import lab.movement.MovementProfile;
import lab.relation.RelationPolicy;
import lab.relation.RelationService;
import lab.relation.Relation;

public class Friday extends Character {
  public class FridayRelationPolicy extends RelationPolicy {
    public FridayRelationPolicy(RelationService relationService, EventBus eventBus) {
      super(relationService, eventBus);
    }

    @Override
    protected void init() {
      eventBus.subscribe(ShoutEvent.class, e -> {
        System.out.println("Услышав крики " + e.character() + ", " + Friday.this + " оглянулся");
        relationService.changeRelation(Friday.this, e.character(), Relation.SCARED);
      });
    }
  }

  public Friday(MovementProfile movementProfile, EventBus eventBus) {
    super("беглец", 100, movementProfile, eventBus);
  }
}
