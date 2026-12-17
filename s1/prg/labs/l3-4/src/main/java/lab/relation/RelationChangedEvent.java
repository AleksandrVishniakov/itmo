package lab.relation;

import lab.event.Event;
import lab.character.Character;

public record RelationChangedEvent(
  Character character,
  Character target,
  Relation relation
) implements Event{};
