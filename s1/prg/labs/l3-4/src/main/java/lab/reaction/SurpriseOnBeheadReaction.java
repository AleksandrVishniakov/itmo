package lab.reaction;

import lab.action.ActionService;
import lab.action.BeheadEvent;
import lab.character.Character;
import lab.event.EventBus;

public class SurpriseOnBeheadReaction extends Reaction {
  private final ActionService actions;

  public SurpriseOnBeheadReaction(Character character, EventBus bus, ActionService actions) {
    super(character, bus);
    this.actions = actions;
  }

  @Override
  public void register() {
    bus.subscribe(BeheadEvent.class, e -> {
      if (!e.executioner().equals(character)) {
        actions.surprise(character, e.executioner());
      }
    });
  }
}
