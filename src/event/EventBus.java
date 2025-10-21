package event;

import java.util.*;

public class EventBus {
    private final Map<Class<?>, List<EventSubscriber>> subscribers = new HashMap<>();

    public <T extends Event> void subscribe(Class<T> eventType, EventSubscriber suscriptor) {
        subscribers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(suscriptor);
    }

    public <T extends Event> void desubscribe(Class<T> eventType, EventSubscriber suscriptor) {
        List<EventSubscriber> list = subscribers.get(eventType);
        if (list != null) list.remove(suscriptor);
    }

    public void publish(Event event) {
        List<EventSubscriber> eventSubscribers = subscribers.getOrDefault(event.getClass(), Collections.emptyList());
        for (EventSubscriber subscriber : eventSubscribers) {
            subscriber.processEvent(event);
        }
    }
}