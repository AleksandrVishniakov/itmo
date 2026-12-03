package lab.character;

import java.util.List;
import java.util.Objects;

import lab.event.EventBus;
import lab.inventory.Inventory;
import lab.inventory.ItemsPickedUpEvent;
import lab.location.Location;
import lab.location.LootableLocation;
import lab.movement.MovementProfile;
import lab.storage.Item;

public abstract class Character {
  protected final String name;
  protected int health;
  protected HealthStatus healthStatus = HealthStatus.ALIVE;
  protected Location location = null;
  protected MovementProfile movementProfile;
  protected EventBus eventBus;
  protected final Inventory inventory = new Inventory();

  protected Character(String name, int health, MovementProfile movementProfile, EventBus eventBus) {
    if (health <= 0) {
      throw new IllegalArgumentException("Invalid health");
    }
    this.name = name;
    this.health = health;
    this.movementProfile = movementProfile;
    this.eventBus = eventBus;
  }

  public void takeDamage(int damage) {
    if (damage < 0) {
      throw new IllegalArgumentException("Damage must not be negative");
    }
    health = Math.max(0, health - damage);

    if (health <= 30) {
      faint();
    } else if (health <= 0) {
      die();
    }
  }

  public boolean isAlive() {
    return healthStatus != HealthStatus.DEAD;
  }

  public String getName() {
    return name;
  }

  public int getHealth() {
    return health;
  }

  public HealthStatus getHealthStatus() {
    return healthStatus;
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

  public Inventory getInventory() {
    return inventory;
  }

  public void pickUp(String id) {
    if (!(location instanceof LootableLocation)) {
      throw new UnsupportedOperationException("Can not take any from location " + location);
    }

    List<Item> items = ((LootableLocation) location).takeAll(id);
    inventory.put(id, items);

    eventBus.notify(new ItemsPickedUpEvent(this, location, id, items));
  }

  private void die() {
    healthStatus = HealthStatus.DEAD;
    eventBus.notify(new HealthStatusChangeEvent(this, healthStatus));
  }

  private void faint() {
    healthStatus = HealthStatus.FAINTED;
    eventBus.notify(new HealthStatusChangeEvent(this, healthStatus));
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
