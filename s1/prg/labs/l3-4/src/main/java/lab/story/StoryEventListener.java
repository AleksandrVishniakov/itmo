package lab.story;

import lab.character.HealthStatusChangeEvent;
import lab.event.EventBus;
import lab.event.EventHandler;
import lab.inventory.ItemsPickedUpEvent;
import lab.movement.MovementEvent;

public class StoryEventListener {
  private class MovementEventHandler implements EventHandler<MovementEvent> {
    @Override
    public void handle(MovementEvent event) {
      System.out.println(event.character() + " " + event.type() + " из " + event.from()
          + " в " + event.to());
    }
  }

  private class ItemsPickedUpEventHandler implements EventHandler<ItemsPickedUpEvent> {
    @Override
    public void handle(ItemsPickedUpEvent event) {
      System.out.println(event.character() + " подобрал " + event.id() + " у " + event.from());
    }
  }

  private class HealthStatusChangeEventHandler implements EventHandler<HealthStatusChangeEvent> {
    @Override
    public void handle(HealthStatusChangeEvent event) {
      System.out.println(event.character() + " " + event.status());
    }
  }

  private EventBus eventBus;

  public StoryEventListener(EventBus eventBus) {
    this.eventBus = eventBus;

    this.eventBus.subscribe(MovementEvent.class, new MovementEventHandler());
    this.eventBus.subscribe(ItemsPickedUpEvent.class,new ItemsPickedUpEventHandler());
    this.eventBus.subscribe(HealthStatusChangeEvent.class,new HealthStatusChangeEventHandler());
  }
}
