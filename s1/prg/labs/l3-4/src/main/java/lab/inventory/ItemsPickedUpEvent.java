package lab.inventory;

import lab.location.Location;
import lab.storage.Item;

import java.util.List;

import lab.character.Character;
import lab.event.Event;

public record ItemsPickedUpEvent(
  Character character,
  Location from,
  String id,
  List<Item> items
) implements Event {};

