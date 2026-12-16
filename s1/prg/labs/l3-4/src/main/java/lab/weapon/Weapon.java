package lab.weapon;

import java.util.Objects;

import lab.storage.Item;
import lab.character.Character;

public abstract class Weapon implements Item {
  protected String name;
  protected int damage;
  protected double accuracy;

  public Weapon(String name, int damage, double accuracy) {
    this.name = name;
    this.damage = damage;
    this.accuracy = accuracy;
  }

  public abstract void attack(Character target);

  public boolean isLoud() {
    return false;
  }

  public double getAccuracy() {
    return accuracy;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Weapon other = (Weapon) o;
    return name.equals(other.name) && damage == other.damage;
  }

  @Override
  public int hashCode() {
    return Objects.hash(getClass(), name, damage);
  }

  @Override
  public String toString() {
    return name;
  }
}
