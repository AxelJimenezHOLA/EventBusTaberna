package components;

import event.BandPlayingEvent;
import event.Event;
import event.EventBus;

public class Band {
    private final EventBus bus;
    public Band(EventBus bus) { this.bus = bus; }

    public void play(String bandName, String song, int duration) {
        Event event = new BandPlayingEvent(bandName, song, duration);
        System.out.printf("[ 🎸 Banda - %s] La banda está tocando: %s%n", event.getFormattedDateTime(),song);
        bus.publish(event);
    }
}