package lab.character;

import java.util.Objects;

public abstract class Character {
  private final String name;
  private int health;

  protected Character(String name, int health) {
    if (health <= 0) {
      throw new IllegalArgumentException("Invalid health");
    }
    this.name = name;
    this.health = health;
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
