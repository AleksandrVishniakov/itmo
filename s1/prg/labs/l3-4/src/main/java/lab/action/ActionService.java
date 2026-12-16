package lab.action;

import lab.event.Notifiable;
import lab.goal.Goal;
import lab.character.Character;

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
}
