package lab.character;

import java.util.Objects;

import lab.location.Location;
import lab.movement.MovementProfile;

public abstract class Character {
  private final String name;
  private int health;
  private Location location = null;
  private MovementProfile movementProfile;

  protected Character(String name, int health, MovementProfile movementProfile) {
    if (health <= 0) {
      throw new IllegalArgumentException("Invalid health");
    }
    this.name = name;
    this.health = health;
    this.movementProfile = movementProfile;
  }

  public void takeDamage(int damage) {
    if (damage < 0) {
      throw new IllegalArgumentException("Damage must not be negative");
    }
    health = Math.max(0, health - damage);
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

  @Override public boolean equals(Object o) {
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
