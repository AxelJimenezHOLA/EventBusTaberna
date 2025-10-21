package components;

import event.Event;
import event.EventBus;
import event.PlacedOrderEvent;

import java.util.List;

public class OrderingSystem {
    private final EventBus bus;

    public OrderingSystem(EventBus bus) { this.bus = bus; }

    public void placeOrder(int tableID, int orderID, List<String> items) {
        Event event = new PlacedOrderEvent(tableID, orderID, items);
        System.out.printf("[ 🛎️ Sistema de pedidos - %s] Se ha recibido un pedido de la mesa no. %d.%n", event.getFormattedDateTime(),tableID);
        bus.publish(event);
    }
}