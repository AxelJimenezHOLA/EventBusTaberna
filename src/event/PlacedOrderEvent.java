package event;

import java.util.List;

public class PlacedOrderEvent extends Event {
    private final int tableID;
    private final int orderID;
    private final List<String> items;

    public PlacedOrderEvent(int tableID, int orderID, List<String> items) {
        this.tableID = tableID;
        this.orderID = orderID;
        this.items = items;
    }

    public int getTableID() { return tableID; }
    public int getOrderID() { return orderID; }
    public List<String> getItems() { return items; }
}