package lab.character;

import lab.event.Event;

public record HealthStatusChangeEvent(Character character, HealthStatus status) implements Event{};
