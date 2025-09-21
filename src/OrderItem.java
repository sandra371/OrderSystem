public class OrderItem {
    private int itemId;
    private String itemName;
    private double itemPrice;

    public OrderItem(int itemId, String itemName, double itemPrice) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    public int getItemId() { return this.itemId; }
    public String getItemName() { return this.itemName; }
    public double getItemPrice() { return this.itemPrice; }

    public void setItemId(int itemId) { this.itemId = itemId; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public void setItemPrice(double itemPrice) { this.itemPrice = itemPrice; }
}