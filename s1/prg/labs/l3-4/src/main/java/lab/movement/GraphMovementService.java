package lab.movement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lab.character.Character;
import lab.event.EventBus;
import lab.event.Event;
import lab.location.Location;

public class GraphMovementService implements MovementService {
  private final Map<Location, List<Route>> graph = new HashMap<>();
  private EventBus eventBus;

  public GraphMovementService(EventBus eventBus) {
    this.eventBus = eventBus;
  }

  @Override
  public double move(Character character, Location destination)
    throws RouteNotFoundException {
    Route route = getRoute(character.getLocation(), destination);

    if (route == null) {
      throw new RouteNotFoundException(character.getLocation(), destination);
    }

    Double speed = character.getMovementProfile().getSpeed(route.type());
    if (speed == null) {
      throw new IllegalStateException(character + " can not " + route.type());
    }

    double time = route.distance() / speed;

    Event event = new MovementEvent(character, character.getLocation(),
      destination, time, route.type());
    eventBus.notify(event);

    character.setLocation(destination);

    return time;
  }

  @Override
  public void connect(Location from, Location to, int distance, MovementType type) {
    Route route = getRoute(from, to);

    if (route != null) {
      return;
    }

    route = new Route(from, to, distance, type);

    if (!graph.containsKey(from)) {
      graph.put(from, new ArrayList<>(List.of(route)));
    } else {
      graph.get(from).add(route);
    }
  }

  @Override
  public void connectBoth(Location from, Location to, int distance, MovementType type) {
    connect(from, to, distance, type);
    connect(to, from, distance, type);
  }

  private Route getRoute(Location from, Location to) {
    if (!graph.containsKey(from)) {
      return null;
    }

    for (Route route : graph.get(from)) {
      if (to.equals(route.to())) {
        return route;
      }
    }

    return null;
  }
}
