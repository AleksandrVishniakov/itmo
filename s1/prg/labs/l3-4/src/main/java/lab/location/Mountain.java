package lab.location;

import java.util.Objects;

public class Mountain {
  private MountainTop top;
  private Foothill foothill;
  private OtherMountainSide otherSide;
  private String name;

  public Mountain(String name) {
    this.name = name;
    top = new MountainTop("вершина " + name);
    foothill = new Foothill("подножие " + name);
    otherSide = new OtherMountainSide("другая сторона " + name);
  }

  public MountainTop top() {
    return this.top;
  }

  public Foothill foothill() {
    return this.foothill;
  }

  public OtherMountainSide otherSide() {
    return otherSide;
  }

  @Override
  public String toString() {
    return this.name;
  }

  @Override public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Mountain other = (Mountain) o;
    return name.equals(other.name)
      && top.equals(other.top)
      && foothill.equals(other.foothill)
      && otherSide.equals(other.otherSide);
  }

  @Override
  public int hashCode() {
    return Objects.hash(getClass(), name, top, foothill, otherSide);
  }
}
