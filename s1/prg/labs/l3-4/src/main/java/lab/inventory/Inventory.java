package lab.inventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import lab.storage.Item;
import lab.storage.Storage;

public class Inventory implements Storage {
  public final Map<String, List<Item>> storage = new HashMap<>();
  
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

    return storage.get(id).getLast();
}

  @Override
  public List<Item> getAll(String id) {
    if (!hasAny(id)) {
      throw new IllegalStateException(this + "has not any "+ id);
    }

    return new ArrayList<>(storage.get(id));
  }

  @Override
  public List<Item> takeAll(String id) {
    List<Item> items = getAll(id);
    storage.get(id).clear();
    return items;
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

