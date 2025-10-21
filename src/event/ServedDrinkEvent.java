package event;

public class ServedDrinkEvent extends Event {
    private final int tableID;
    private final String drinkType;

    public ServedDrinkEvent(int tableID, String drinkType) {
        this.tableID = tableID;
        this.drinkType = drinkType;
    }

    public int getTableID() { return tableID; }
    public String getDrinkType() { return drinkType; }
}