package components;

import event.*;
import event.EventBus;

public class LEDPanel implements EventSubscriber {
    public LEDPanel(EventBus bus) {
        bus.subscribe(ServedDrinkEvent.class, this);
        bus.subscribe(PreparedFoodEvent.class, this);
        bus.subscribe(BandPlayingEvent.class, this);
    }

    @Override
    public void processEvent(Event event) {
        StringBuilder sb = new StringBuilder("[ 🚨 Panel LED - ")
                .append(event.getFormattedDateTime())
                .append("] ");

        switch (event) {
            case ServedDrinkEvent e -> sb
                    .append("¡Nueva bebida servida en mesa ")
                    .append(e.getDrinkType())
                    .append("!");
            case PreparedFoodEvent e -> sb
                    .append("¡Comida lista: ")
                    .append(e.getFoodType())
                    .append("!");
            case BandPlayingEvent e -> sb
                    .append("Tocando: ")
                    .append(e.getSongName())
                    .append(" por ")
                    .append(e.getBandName())
                    .append("!");
            default -> System.err.println("Evento no disponible: " + event);
        }
        System.out.println(sb);
    }
}