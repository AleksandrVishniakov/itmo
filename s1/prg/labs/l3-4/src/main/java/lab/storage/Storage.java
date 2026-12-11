package lab.storage;

import java.util.List;

public interface Storage {
  void put(Item item);
  void putAll(List<Item> itemsToAdd);
  <T extends Item> boolean has(Class<T> type);
  <T extends Item> T peek(Class<T> type);
  <T extends Item> T take(Class<T> type);
  <T extends Item> List<T> takeAll(Class<T> type);
}
