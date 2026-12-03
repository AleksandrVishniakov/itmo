package lab.character;

import lab.event.EventBus;
import lab.fight.FightFinishedEvent;
import lab.movement.MovementProfile;
import lab.relation.RelationPolicy;
import lab.relation.RelationService;
import lab.relation.Relation;

public class Bandit extends Character {
  public class BanditRelationPolicy extends RelationPolicy {
      public BanditRelationPolicy(RelationService relationService, EventBus eventBus) {
        super(relationService, eventBus);
      }

	  @Override
	  protected void init() {
      eventBus.subscribe(FightFinishedEvent.class, e -> {
        if (Bandit.this.getHealthStatus().equals(HealthStatus.ALIVE)) {
          relationService.changeRelation(Bandit.this, e.winner(), Relation.SCARED);
        }
      });
	  }
  }
  
  public Bandit(MovementProfile movementProfile, EventBus eventBus) {
    super("дикарь", 100, movementProfile, eventBus);
  }
}
