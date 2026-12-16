package lab.reaction;

import lab.action.ActionService;
import lab.character.Character;
import lab.event.EventBus;
import lab.fight.GunshotEvent;

public class FearOfGunshotReaction extends Reaction {
  private final ActionService actions;
  private boolean confused = false;

  public FearOfGunshotReaction(Character character, EventBus bus, ActionService actions) {
    super(character, bus);
    this.actions = actions;
  }

  @Override
  public void register() {
    bus.subscribe(GunshotEvent.class, e -> {
      if (confused || e.shooter().equals(character)) {
        return;
      }

      confused = true;
      actions.confuse(character);
    });
  }
}
