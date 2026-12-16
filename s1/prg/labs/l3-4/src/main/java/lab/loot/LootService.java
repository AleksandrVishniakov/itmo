package lab.loot;

import java.util.List;

import lab.character.Character;
import lab.event.Notifiable;
import lab.storage.Item;
import lab.location.LootableLocation;

public class LootService {
  private final Notifiable events;

  public LootService(Notifiable events) {
    this.events = events;
  }

  public <T extends Item> List<T> pickUp(Character character, Class<T> type) {
    if (!(character.getLocation() instanceof LootableLocation)) {
      throw new UnsupportedOperationException("can not take any from " + character.getLocation());
    }

    LootableLocation location = (LootableLocation) character.getLocation();

    if (!location.getStorage().has(type)) {
      throw new IllegalStateException(character + " not found any " + type + " at " + location);
    }

    List<T> items = location.getStorage().takeAll(type);
    character.getInventory().putAll((List<Item>) items);

    events.notify(new ItemsPickedUpEvent(character, location, items));

    return items;
  }

  public <T extends Item> T take(Character character, Class<T> type) {
    if (!character.getInventory().has(type)) {
      throw new IllegalStateException(character + " has not any " + type);
    }

    T item = character.getInventory().take(type);

    events.notify(new ItemTakenEvent(character, item));

    return item;
  }

  public <T extends Item> T transfer(Character from, Character to, Class<T> type) {
    if (!from.getInventory().has(type)) {
      throw new IllegalStateException(from + " has not any " + type);
    }

    T item = from.getInventory().take(type);
    to.getInventory().put(item);

    events.notify(new ItemTransferredEvent(from, to, item));

    return item;
  }
}
