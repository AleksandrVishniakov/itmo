package lab;

import lab.event.Event;
import lab.event.EventBus;
import lab.event.ImmediateEventBus;

public class Main {
  private record MyEvent(String text) implements Event{};

  public static void main(String[] args) {
    EventBus bus = new ImmediateEventBus();

    bus.subscribe(MyEvent.class, e -> System.out.println(e.text));

    MyEvent evt = new MyEvent("Hello");

    bus.notify(evt);
  } 
}
