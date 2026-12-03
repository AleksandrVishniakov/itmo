package lab.story;

import lab.event.EventBus;
import lab.event.EventHandler;
import lab.movement.MovementEvent;

public class StoryEventListener {
  private class MovementEventHandler implements EventHandler<MovementEvent> {
    @Override
    public void handle(MovementEvent event) {
      System.out.println(event.character() + " " + event.type() + " из " + event.from()
          + " в " + event.to());
    }
  }

  private EventBus eventBus;

  public StoryEventListener(EventBus eventBus) {
    this.eventBus = eventBus;

    this.eventBus.subscribe(MovementEvent.class, new MovementEventHandler());
  }
}
