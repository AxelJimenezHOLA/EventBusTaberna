package event;

public interface EventSubscriber {
    void processEvent(Event event);
}