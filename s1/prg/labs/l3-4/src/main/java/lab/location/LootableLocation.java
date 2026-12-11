package lab.location;

import lab.storage.ItemStorage;
import lab.storage.Storage;

public abstract class LootableLocation extends Location {
  private final Storage storage = new ItemStorage();
  
  public LootableLocation(String name) {
    super(name);
  }

  public Storage getStorage() {
    return storage;
  }
}
