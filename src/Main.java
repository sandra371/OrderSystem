import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        OrderItem item1 = new OrderItem(1, "Laptop", 1000.0);
        OrderItem item2 = new OrderItem(2, "Ipad", 50.0);
        OrderItem item3 = new OrderItem(3, "Keyboard", 100.0);

        List<OrderItem> itemsList = new ArrayList<>();
        itemsList.add(item1);
        itemsList.add(item2);
        itemsList.add(item3);


        Customer regularCustomer = new Customer(1, "Sandra", "Awad", "sandra@mail.com",
                "123 Street", "REGULAR", null);

        Customer vipCustomer = new Customer(2, "Meret", "Naser", "meret@mail.com",
                "456 Street", "VIP", 0.1);


        RegularOrder regularOrder = new RegularOrder(101, "Regular Order 1",
                "123 Street", itemsList, regularCustomer, "CASH", new Date());

        System.out.println("Regular Order Total Price: $" + regularOrder.getTotalPrice());


        VIPOrder vipOrder = new VIPOrder(102, "VIP Order 1",
                "456 Street", itemsList, vipCustomer, "CREDIT CARD", new Date());

        System.out.println("VIP Order Total Price (after discount): $" + vipOrder.getTotalPrice());


        System.out.println("Regular Customer Favorite Items:");
        for (OrderItem i : regularCustomer.getFavoriteItems()) {
            System.out.println("- " + i.getItemName());
        }

        System.out.println("VIP Customer Favorite Items:");
        for (OrderItem i : vipCustomer.getFavoriteItems()) {
            System.out.println("- " + i.getItemName());
        }

        Gift gift = new Gift();
        vipCustomer.receiveGift(gift);
        vipCustomer.openGift();
    }
}

