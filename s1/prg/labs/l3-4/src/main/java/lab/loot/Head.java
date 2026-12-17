package lab.loot;

import java.util.Objects;

import lab.character.Character;
import lab.storage.Item;

public class Head implements Item {
  private final Character owner;

  public Head(Character owner) {
    this.owner = owner;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    return owner.equals(((Head) o).owner);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getClass(), owner);
  }

  @Override
  public String toString() {
    return "голову " + owner;
  }
}
