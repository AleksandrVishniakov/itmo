package lab.storage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ItemStorage implements Storage {
  private final Map<Class<? extends Item>, List<Item>> items = new HashMap<>();

  @Override
  public void put(Item item) {
    if (items.containsKey(item.getClass())) {
      items.get(item.getClass()).add(item);
    } else {
      items.put(item.getClass(), new ArrayList<>(List.of(item)));
    }
  }

  @Override
  public void putAll(List<Item> itemsToAdd) {
    for (Item item : itemsToAdd) {
      put(item);
    }
  }

  @Override
  public <T extends Item> boolean has(Class<T> type) {
    if (!items.containsKey(type)) {
      return false;
    }

    return items.get(type).size() > 0;
  }

  @Override
  public <T extends Item> T peek(Class<T> type) {
    if (!has(type)) {
      throw new IllegalStateException("can not take item " + type.getName());
    }

    return type.cast(items.get(type).getLast());
  }

  @Override
  public <T extends Item> T take(Class<T> type) {
    if (!has(type)) {
      throw new IllegalStateException("can not take item " + type.getName());
    }

    T item = type.cast(items.get(type).getLast());
    items.get(type).removeLast();
    
    return item; 
  }

  @Override
  public <T extends Item> List<T> takeAll(Class<T> type) {
    if (!has(type)) {
      throw new IllegalStateException("can not take item " + type.getName());
    }
    
    List<T> result = new ArrayList<>();

    for (Item item : items.get(type)) {
      result.add(type.cast(item));
    }

    items.get(type).clear();
    
    return result;
  }
}
