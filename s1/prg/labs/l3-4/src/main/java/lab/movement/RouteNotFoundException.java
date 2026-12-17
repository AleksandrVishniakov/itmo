package lab.movement;

import lab.location.Location;

public class RouteNotFoundException extends Exception {
  private final Location from;
  private final Location to;

  public RouteNotFoundException(Location from, Location to) {
    this.from = from;
    this.to = to;
  }

  public Location getFrom() {
    return from;
  }

  public Location getTo() {
    return to;
  }

  @Override
  public String getMessage() {
    return "Route not found: " + from + " -> " + to;
  }
}
