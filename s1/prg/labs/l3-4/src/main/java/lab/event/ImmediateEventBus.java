package lab.event;

import java.util.ArrayList;
import java.util.List;

public class ImmediateEventBus implements EventBus {
  private record Subscription(Class<? extends Event> type, EventHandler<? extends Event> handler) {}

  private final List<Subscription> subscriptions = new ArrayList<>();
    
	@Override
	public <E extends Event> void subscribe(Class<E> type, EventHandler<E> handler) {
	  subscriptions.add(new Subscription(type, handler));
	}

	@Override
	public void notify(Event event) {
	  for (Subscription subscription : subscriptions) {
	    if (subscription.type().isAssignableFrom(event.getClass())) {
	      EventHandler<Event> handler = (EventHandler<Event>) subscription.handler();
	      handler.handle(event);
	    } 
	  }
	}
}
