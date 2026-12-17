package lab.reaction;

import lab.event.EventBus;
import lab.character.Character;

public abstract class Reaction {
  protected final EventBus bus;
  protected final Character character;

  public Reaction(Character character, EventBus bus) {
    this.bus = bus;
    this.character = character;
  }
  
  public abstract void register();
}
