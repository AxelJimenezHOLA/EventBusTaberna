package components;

import event.*;
import event.EventBus;

import java.util.Set;

public class Bar implements EventSubscriber {
    private final EventBus bus;

    Set<String> availableDrinks = Set.of(
            "soda",
            "vino",
            "cerveza",
            "agua",
            "whisky"
    );

    public Bar(EventBus bus) {
        this.bus = bus;
        bus.subscribe(PlacedOrderEvent.class, this);
    }

    @Override
    public void processEvent(Event event) {
        if (event instanceof PlacedOrderEvent pedido) {
            for (String item : pedido.getItems()) {
                if (availableDrinks.contains(item.toLowerCase())) {
                    System.out.printf("[ 🍺 Bar - %s] Consiguiendo bebida: %s%n", event.getFormattedDateTime(),item);

                    new Thread(() -> {
                        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
                        bus.publish(new ServedDrinkEvent(pedido.getTableID(), item));
                    }).start();
                }
            }
        }
    }
}