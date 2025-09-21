import java.util.Date;
import java.util.List;

public class VIPOrder extends Order implements Calculator {

    public VIPOrder(int orderId, String orderName, String deliveryAddress, List<OrderItem> items,
                    Customer orderCustomer, String paymentType, Date orderDate) {
        super(orderId, orderName, deliveryAddress, items, orderCustomer, paymentType, orderDate);

        if (!orderCustomer.getCustomerType().equals("VIP")) {
            throw new IllegalArgumentException("Customer is not VIP");
        }

        super.setTotalPrice(calculateTotalPrice());
    }

    @Override
    public double calculateTotalPrice() {
        double total = 0;
        for (OrderItem item : getItems()) {
            total += item.getItemPrice();
        }

        Double discount = getOrderCustomer().getCustomerDiscount();
        if (discount != null) {
            total = total - (total * discount);
        }

        return total;
    }
}