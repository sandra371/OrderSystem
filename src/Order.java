import java.util.Date;
import java.util.List;

public abstract class Order {
    private int orderId;
    private String orderName;
    private String deliveryAddress;
    private List<OrderItem> items;
    private Customer orderCustomer;
    private double totalPrice;
    private String paymentType;
    private Date orderDate;

    public Order(int orderId, String orderName, String deliveryAddress, List<OrderItem> items,
                 Customer orderCustomer, String paymentType, Date orderDate) {
        this.orderId = orderId;
        this.orderName = orderName;
        this.deliveryAddress = deliveryAddress;
        this.items = items;
        this.orderCustomer = orderCustomer;
        this.paymentType = paymentType;
        this.orderDate = orderDate;

        for (OrderItem item : this.items) {
            orderCustomer.addFavoriteItem(item);
        }
    }

    public int getOrderId() { return this.orderId; }
    public String getOrderName() { return this.orderName; }
    public String getDeliveryAddress() { return this.deliveryAddress; }
    public List<OrderItem> getItems() { return this.items; }
    public Customer getOrderCustomer() { return this.orderCustomer; }
    public double getTotalPrice() { return this.totalPrice; }
    public String getPaymentType() { return this.paymentType; }
    public Date getOrderDate() { return this.orderDate; }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}