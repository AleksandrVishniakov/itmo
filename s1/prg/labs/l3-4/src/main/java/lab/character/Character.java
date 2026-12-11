package lab.character;

import java.util.Objects;

import lab.goal.Goal;
import lab.location.Location;
import lab.movement.MovementProfile;
import lab.storage.ItemStorage;
import lab.storage.Storage;

public class Character {
  protected final String name;
  protected int health=100;
  protected Location location = null;
  protected MovementProfile movementProfile;
  protected final Storage inventory = new ItemStorage();

  protected Goal goal = null;

  public Character(String name, MovementProfile movementProfile) {
    if (health <= 0) {
      throw new IllegalArgumentException("Invalid health");
    }
    this.name = name;
    this.movementProfile = movementProfile;
  }

  public void takeDamage(int damage) {
    if (damage < 0) {
      throw new IllegalArgumentException("damage must not be negative");
    }
    health = Math.max(0, health - damage);
  }

  public void setGoal(Goal goal) {
    this.goal = goal;
  }

  public boolean canAct() {
    return health > 30;
  }

  public boolean isAlive() {
    return health > 0;
  }

  public String getName() {
    return name;
  }

  public int getHealth() {
    return health;
  }

  public Location getLocation() {
    return location;
  }

  public void setLocation(Location location) {
    this.location = location;
  }

  public MovementProfile getMovementProfile() {
    return movementProfile;
  }

  public Storage getInventory() {
    return inventory;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Character other = (Character) o;
    return name.equals(other.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getClass(), name);
  }

  @Override
  public String toString() {
    return name;
  }
}
