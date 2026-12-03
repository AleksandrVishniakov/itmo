package lab.inventory;

import lab.character.Character;
import lab.storage.Item;
import lab.event.Event;

public record ItemTakenEvent(
  Character character,
  String id,
  Item item
) implements Event {}
