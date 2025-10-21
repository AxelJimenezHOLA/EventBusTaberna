package event;

public class PreparedFoodEvent extends Event {
    private final int orderID;
    private final String foodType;

    public PreparedFoodEvent(int orderID, String foodType) {
        this.orderID = orderID;
        this.foodType = foodType;
    }

    public int getOrderID() { return orderID; }
    public String getFoodType() { return foodType; }
}