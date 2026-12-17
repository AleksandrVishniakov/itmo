package lab.movement;

import lab.location.Location;
import lab.character.Character;

public interface MovementService {
  public double move(Character character, Location destination) throws RouteNotFoundException;
  public void connect(Location from, Location to, int distance, MovementType type);
  public void connectBoth(Location from, Location to, int distance, MovementType type);
}
