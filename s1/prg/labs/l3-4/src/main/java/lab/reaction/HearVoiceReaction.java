package lab.reaction;

import lab.action.ActionService;
import lab.action.SpeechEvent;
import lab.character.Character;
import lab.event.EventBus;

public class HearVoiceReaction extends Reaction {
  private final ActionService actions;

  public HearVoiceReaction(Character character, EventBus bus, ActionService actions) {
    super(character, bus);
    this.actions = actions;
  }

  @Override
  public void register() {
    bus.subscribe(SpeechEvent.class, e -> {
      if (e.listener().equals(character) && character.getYearsAlone() > 0) {
        actions.hearVoice(character);
      }
    });
  }
}
