package lab.loot;

import lab.event.Event;
import lab.character.Character;
import lab.storage.Item;

public record ItemTakenEvent(
  Character character,
  Item item
) implements Event {}
