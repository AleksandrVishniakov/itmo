package lab.loot;

import lab.event.Event;
import lab.storage.Item;
import lab.character.Character;

public record ItemTransferredEvent(Character from, Character to, Item item) implements Event {
}
