package lab.storage;

import java.util.List;

public interface Storage {
  public boolean hasAny(String id);
  public Item getOne(String id);
  public List<Item> getAll(String id);
  public List<Item> takeAll(String id);
  public void put(String id, List<Item> items);
}
