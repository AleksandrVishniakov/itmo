package lab.relation;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lab.event.EventBus;
import lab.character.Character;

public class RelationService {
  private final Map<Character, Map<Character, Relation>> relations = new HashMap<>();
  private EventBus eventBus;

  public RelationService(EventBus eventBus) {
    this.eventBus = eventBus;
  }

  public void setCharacters(List<Character> characters) {
    for (Character character : characters) {
      Map<Character, Relation> rel = new HashMap<>();
      for (Character other : characters) {
        if (!character.equals(other)) {
          rel.put(other, Relation.HOSTILE);
        }
      }

      this.relations.put(character, rel);
    }
  }

  public void changeRelation(Character character, Character target, Relation relation) {
    if (this.relations.get(character).get(target) == relation) {
      return;
    }

    this.relations.get(character).put(target, relation);
    eventBus.notify(new RelationChangedEvent(character, target, relation));
  }

  public Relation getRelation(Character character, Character target) {
    return relations.get(character).get(target);
  }
}
