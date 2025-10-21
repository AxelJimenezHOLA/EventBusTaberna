package components;

import event.BandPlayingEvent;
import event.Event;
import event.EventBus;
import event.EventSubscriber;

public class SoundSystem implements EventSubscriber {
    public SoundSystem(EventBus bus) { bus.subscribe(BandPlayingEvent.class, this); }

    @Override
    public void processEvent(Event event) {
        if (event instanceof BandPlayingEvent e) {
            System.out.printf(
                    "[ 🔊 Sistema de sonido - %s] Ajustando ecualizador para: [%s]%n",
                    e.getFormattedDateTime(),
                    e.getSongName()
            );
        }
    }
}