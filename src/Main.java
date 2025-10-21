import components.*;
import event.EventBus;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EventBus bus = new EventBus();

        new Bar(bus);
        new Kitchen(bus);
        new SoundSystem(bus);
        new LEDPanel(bus);
        new SmokeMachineSystem(bus);

        OrderingSystem orders = new OrderingSystem(bus);
        Band band = new Band(bus);

        orders.placeOrder(5, 123, List.of("Cerveza", "Hamburguesa"));
        //band.play("Los Seguidores de Dijkstra", "El Algoritmo del Amor", 180);
        band.play("DragonForce", "Through the Fire and Flames", 442);
    }
}