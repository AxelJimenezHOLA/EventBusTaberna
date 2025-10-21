package components;

import event.*;
import event.EventBus;

import java.util.Set;

public class Kitchen implements EventSubscriber {
    private final EventBus bus;
    Set<String> availableFoods = Set.of(
            "hamburguesa",
            "hotdog",
            "tacos",
            "huevos",
            "hotcakes"
    );

    public Kitchen(EventBus bus) {
        this.bus = bus;
        bus.subscribe(PlacedOrderEvent.class, this);
    }

    @Override
    public void processEvent(Event event) {
        if (event instanceof PlacedOrderEvent pedido) {
            for (String item : pedido.getItems()) {
                if (availableFoods.contains(item.toLowerCase())) {
                    System.out.printf("[ 🔪 Cocina - %s] Preparando comida: %s%n", event.getFormattedDateTime(),item);
                    new Thread(() -> {
                        try { Thread.sleep(5000); } catch (InterruptedException ignored) {}
                        bus.publish(new PreparedFoodEvent(pedido.getOrderID(), item));
                    }).start();
                }
            }
        }
    }
}