package lab.location;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import lab.storage.Item;
import lab.storage.Storage;

public abstract class LootableLocation extends Location implements Storage {
  public final Map<String, List<Item>> storage = new HashMap<>();
  
  public LootableLocation(String name) {
    super(name);
  }

  @Override
  public boolean hasAny(String id) {
    if (!storage.containsKey(id)) {
      return false;
    }

    return !storage.get(id).isEmpty();
  }

  @Override
  public Item getOne(String id) {
    if (!hasAny(id)) {
      throw new IllegalStateException(this + "has not any "+ id);
    }

    Item item = storage.get(id).getLast();
    storage.get(id).removeLast();

    return item;
 }

  @Override
  public List<Item> getAll(String id) {
    if (!hasAny(id)) {
      throw new IllegalStateException(this + "has not any "+ id);
    }

    List<Item> items = new ArrayList<>(storage.get(id));
    storage.get(id).clear();

    return items;
  }

  @Override
  public List<Item> takeAll(String id) {
    return getAll(id);
  }

  @Override
  public void put(String id, List<Item> items) {
    if (hasAny(id)) {
      storage.get(id).addAll(items);
    } else {
      storage.put(id, new LinkedList<>(items));
    }
  } 
}
