package lab.action;

import lab.event.Notifiable;
import lab.goal.Goal;
import lab.character.Character;
import lab.loot.Head;

public class ActionService {
  private final Notifiable events;

  public ActionService(Notifiable events) {
    this.events = events;
  }

  public void shout(Character character) {
    events.notify(new ShoutEvent(character));
  }

  public void assignGoal(Character character, Goal goal) {
    character.setGoal(goal);
    events.notify(new GoalChangedEvent(character, goal));
  }

  public void gesture(Character character, Character target, Gesture gesture) {
    events.notify(new GestureEvent(character, target, gesture));
  }

  public void wantServe(Character servant, Character master) {
    events.notify(new WantServeEvent(servant, master));
  }

  public void recover(Character character, int amount) {
    character.heal(amount);
    events.notify(new CharacterRecoveredEvent(character));
  }

  public void notFire(Character character) {
    events.notify(new NotFireEvent(character));
  }

  public void aim(Character attacker, Character target) {
    events.notify(new AimEvent(attacker, target));
  }

  public void confuse(Character character) {
    events.notify(new ConfusedEvent(character));
  }

  public void approach(Character character, Character target) {
    events.notify(new ApproachEvent(character, target));
  }

  public void shake(Character character) {
    events.notify(new ShakeEvent(character));
  }

  public void speak(Character speaker, Character listener) {
    events.notify(new SpeechEvent(speaker, listener));
  }

  public void hearVoice(Character listener) {
    int years = listener.getYearsAlone();
    listener.setYearsAlone(0);
    events.notify(new HumanVoiceHeardEvent(listener, years));
  }

  public void behead(Character executioner, Character victim) {
    if (victim.isAlive()) {
      throw new IllegalStateException(victim + " is still alive");
    }
    executioner.getInventory().put(new Head(victim));
    events.notify(new BeheadEvent(executioner, victim));
  }

  public void surprise(Character character, Character target) {
    events.notify(new SurprisedEvent(character, target));
  }

  public void inspect(Character inspector, Character body) {
    if (body.isAlive()) {
      throw new IllegalStateException(body + " is still alive");
    }
    events.notify(new BodyInspectedEvent(inspector, body));
  }
}
