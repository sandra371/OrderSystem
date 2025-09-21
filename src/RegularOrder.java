import java.util.Date;
import java.util.List;

public class RegularOrder extends Order implements Calculator {

    public RegularOrder(int orderId, String orderName, String deliveryAddress, List<OrderItem> items,
                        Customer orderCustomer, String paymentType, Date orderDate) {
        super(orderId, orderName, deliveryAddress, items, orderCustomer, paymentType, orderDate);

        super.setTotalPrice(calculateTotalPrice());
    }

    @Override
    public double calculateTotalPrice() {
        double total = 0;
        for (OrderItem item : getItems()) {
            total += item.getItemPrice();
        }
        return total;
    }
}