package lab.event;

public interface Subscribable {
  <E extends Event> void subscribe(Class<E> type, EventHandler<E> handler);
}
