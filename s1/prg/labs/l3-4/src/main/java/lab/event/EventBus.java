package lab.event;

public interface EventBus {
  <E extends Event> void subscribe(Class<E> type, EventHandler<E> handler);
  void notify(Event event);
}
