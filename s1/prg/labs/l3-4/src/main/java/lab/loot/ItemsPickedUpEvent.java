package lab.loot;

import java.util.List;

import lab.event.Event;
import lab.location.Location;
import lab.storage.Item;
import lab.character.Character;

public record ItemsPickedUpEvent(
  Character character,
  Location from,
  List<? extends Item> items
) implements Event {}
