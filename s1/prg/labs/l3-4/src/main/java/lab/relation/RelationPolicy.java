package lab.relation;

import lab.event.EventBus;

public abstract class RelationPolicy {
  protected RelationService relationService;
  protected EventBus eventBus;

  public RelationPolicy(RelationService relationService, EventBus eventBus) {
    this.relationService = relationService;
    this.eventBus = eventBus;
    init();
  }

  protected abstract void init();
}
