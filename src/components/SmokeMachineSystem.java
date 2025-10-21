package components;

import event.BandPlayingEvent;
import event.Event;
import event.EventBus;
import event.EventSubscriber;

public class SmokeMachineSystem implements EventSubscriber {
    public SmokeMachineSystem(EventBus bus) { bus.subscribe(BandPlayingEvent.class, this); }

    @Override
    public void processEvent(Event event) {
        if (event instanceof BandPlayingEvent e &&
            e.getSongName().equalsIgnoreCase("Through the Fire and Flames")) {
            System.out.printf("[ 💨 Sistema de humo - %s] ¡Efectos de humo activados!%n", event.getFormattedDateTime());
        }
    }
}