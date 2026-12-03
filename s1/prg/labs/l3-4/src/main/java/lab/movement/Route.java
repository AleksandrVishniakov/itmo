package lab.movement;

import lab.location.Location;

public record Route(Location from, Location to, double distance, MovementType type) {
  public Route {
    if (distance < 0) {
      throw new IllegalArgumentException("Distance must be positive");
    }
  }
}
